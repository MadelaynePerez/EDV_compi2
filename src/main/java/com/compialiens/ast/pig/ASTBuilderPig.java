package com.compialiens.ast.pig;

import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.TerminalNode;
import pig.PigLatinParser;
import pig.PigLatinParserBaseVisitor;

public class ASTBuilderPig extends PigLatinParserBaseVisitor<NodoASTPig> {

    @Override
    public NodoASTPig visitPrograma(PigLatinParser.ProgramaContext ctx) {
        ProgramaASTPig programa = new ProgramaASTPig(linea(ctx), columna(ctx));

        for (PigLatinParser.ImportacionContext impCtx : ctx.importacion()) {
            NodoASTPig nodo = visit(impCtx);
            if (nodo instanceof ImportASTPig) {
                programa.agregarImport((ImportASTPig) nodo);
            }
        }

        if (ctx.seccionVariables() != null) {
            visit(ctx.seccionVariables());
            for (PigLatinParser.DeclaracionContext declCtx : ctx.seccionVariables().declaracion()) {
                NodoASTPig decl = visit(declCtx);
                if (decl instanceof SentenciaASTPig) {
                    programa.agregarVariableGlobal((SentenciaASTPig) decl);
                }
            }
        }

        if (ctx.seccionPrincipal() != null) {
            for (PigLatinParser.SentenciaContext sentCtx : ctx.seccionPrincipal().sentencia()) {
                for (SentenciaASTPig nodo : construirSentencias(sentCtx)) {
                    programa.agregarSentenciaPrincipal(nodo);
                }
            }
        }

        return programa;
    }

    @Override
    public NodoASTPig visitImportacion(PigLatinParser.ImportacionContext ctx) {
        PigLatinParser.RutaModuloContext rutaCtx = ctx.rutaModulo();
        boolean comodin = rutaCtx != null && rutaCtx.MULTIPLICACION() != null;

        List<String> partes = new ArrayList<>();
        if (rutaCtx != null) {
            for (TerminalNode id : rutaCtx.IDENTIFICADOR()) {
                partes.add(id.getText());
            }
        }
        String rutaBase = String.join(".", partes);

        return new ImportASTPig(rutaBase, comodin, linea(ctx), columna(ctx));
    }

    @Override
    public NodoASTPig visitDeclaracion(PigLatinParser.DeclaracionContext ctx) {
        if (ctx.declaracionVariable() != null) {
            return visit(ctx.declaracionVariable());
        }
        if (ctx.declaracionArreglo() != null) {
            return visit(ctx.declaracionArreglo());
        }
        return null;
    }

    @Override
    public NodoASTPig visitDeclaracionVariable(PigLatinParser.DeclaracionVariableContext ctx) {
        String nombre = ctx.IDENTIFICADOR(0).getText();
        String tipo;
        String tipoReferencia = null;
        ExpresionASTPig inicializador = null;

        if (ctx.crearObjeto() != null) {
            NuevoObjetoASTPig nuevoObj = (NuevoObjetoASTPig) visit(ctx.crearObjeto());
            inicializador = nuevoObj;
            if (ctx.IDENTIFICADOR().size() > 1) {
                tipo = ctx.IDENTIFICADOR(1).getText();
            } else {
                tipo = nuevoObj.getTipoObjeto();
            }
            tipoReferencia = tipo;
        } else if (ctx.NULL() != null) {
            tipo = ctx.IDENTIFICADOR(1).getText();
            tipoReferencia = tipo;
            inicializador = new LiteralASTPig(null, "null", linea(ctx), columna(ctx));
        } else {
            tipo = ctx.tipo().getText();
            if (ctx.tipo().IDENTIFICADOR() != null) {
                tipoReferencia = ctx.tipo().IDENTIFICADOR().getText();
            }
            if (ctx.valorInicial() != null) {
                NodoASTPig val = visit(ctx.valorInicial());
                if (val instanceof ExpresionASTPig) {
                    inicializador = (ExpresionASTPig) val;
                }
            }
        }

        return new DeclaracionASTPig(
                nombre,
                tipo,
                tipoReferencia,
                List.of(),
                inicializador,
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitDeclaracionArreglo(PigLatinParser.DeclaracionArregloContext ctx) {
        String nombre = ctx.IDENTIFICADOR().getText();
        String tipo = ctx.tipo().getText();
        String tipoReferencia = ctx.tipo().IDENTIFICADOR() != null
                ? ctx.tipo().IDENTIFICADOR().getText()
                : null;

        List<Integer> dimensiones = new ArrayList<>();
        for (TerminalNode enteroNode : ctx.ENTERO()) {
            try {
                dimensiones.add(Integer.parseInt(enteroNode.getText()));
            } catch (NumberFormatException ex) {
                dimensiones.add(0);
            }
        }

        ExpresionASTPig inicializador = null;
        if (ctx.listaLlaves() != null) {
            NodoASTPig lista = visit(ctx.listaLlaves());
            if (lista instanceof ExpresionASTPig) {
                inicializador = (ExpresionASTPig) lista;
            }
        }

        return new DeclaracionASTPig(
                nombre,
                tipo,
                tipoReferencia,
                dimensiones,
                inicializador,
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitValorInicial(PigLatinParser.ValorInicialContext ctx) {
        if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }
        if (ctx.listaLlaves() != null) {
            return visit(ctx.listaLlaves());
        }
        return null;
    }

    @Override
    public NodoASTPig visitListaLlaves(PigLatinParser.ListaLlavesContext ctx) {
        InicializadorListaASTPig lista = new InicializadorListaASTPig(linea(ctx), columna(ctx));
        for (PigLatinParser.ElementoLlaveContext elem : ctx.elementoLlave()) {
            NodoASTPig val = visit(elem);
            if (val instanceof ExpresionASTPig) {
                lista.agregarValor((ExpresionASTPig) val);
            }
        }
        return lista;
    }

    @Override
    public NodoASTPig visitElementoLlave(PigLatinParser.ElementoLlaveContext ctx) {
        if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }
        if (ctx.listaLlaves() != null) {
            return visit(ctx.listaLlaves());
        }
        return null;
    }

    @Override
    public NodoASTPig visitCrearObjeto(PigLatinParser.CrearObjetoContext ctx) {
        NuevoObjetoASTPig nuevo = new NuevoObjetoASTPig(
                ctx.IDENTIFICADOR().getText(),
                linea(ctx),
                columna(ctx)
        );
        if (ctx.listaArgumentos() != null) {
            for (PigLatinParser.ExpresionContext expr : ctx.listaArgumentos().expresion()) {
                NodoASTPig arg = visit(expr);
                if (arg instanceof ExpresionASTPig) {
                    nuevo.agregarArgumento((ExpresionASTPig) arg);
                }
            }
        }
        return nuevo;
    }

    @Override
    public NodoASTPig visitBloque(PigLatinParser.BloqueContext ctx) {
        BloqueASTPig bloque = new BloqueASTPig(linea(ctx), columna(ctx));
        for (PigLatinParser.SentenciaContext sentencia : ctx.sentencia()) {
            for (SentenciaASTPig generada : construirSentencias(sentencia)) {
                bloque.agregarSentencia(generada);
            }
        }
        return bloque;
    }

    @Override
    public NodoASTPig visitAsignacion(PigLatinParser.AsignacionContext ctx) {
        return new AsignacionASTPig(
                (ExpresionASTPig) visit(ctx.acceso()),
                "=",
                (ExpresionASTPig) visit(ctx.expresion()),
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitLectura(PigLatinParser.LecturaContext ctx) {
        ExpresionASTPig destino = ctx.acceso() != null ? (ExpresionASTPig) visit(ctx.acceso()) : null;
        return new LecturaASTPig(destino, linea(ctx), columna(ctx));
    }

    @Override
    public NodoASTPig visitSentenciaSi(PigLatinParser.SentenciaSiContext ctx) {
        List<PigLatinParser.ExpresionContext> condiciones = ctx.expresion();
        List<PigLatinParser.BloqueContext> bloques = ctx.bloque();

        BloqueASTPig bloqueElse = null;
        if (bloques.size() > condiciones.size()) {
            bloqueElse = (BloqueASTPig) visit(bloques.get(bloques.size() - 1));
        }

        for (int i = condiciones.size() - 1; i >= 1; i--) {
            ExpresionASTPig cond = (ExpresionASTPig) visit(condiciones.get(i));
            BloqueASTPig verd = (BloqueASTPig) visit(bloques.get(i));

            IfASTPig ifAnidado = new IfASTPig(
                    cond,
                    verd,
                    bloqueElse,
                    linea(condiciones.get(i)),
                    columna(condiciones.get(i))
            );

            BloqueASTPig contenedor = new BloqueASTPig(
                    linea(condiciones.get(i)),
                    columna(condiciones.get(i))
            );
            contenedor.agregarSentencia(ifAnidado);
            bloqueElse = contenedor;
        }

        return new IfASTPig(
                (ExpresionASTPig) visit(condiciones.get(0)),
                (BloqueASTPig) visit(bloques.get(0)),
                bloqueElse,
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitSentenciaDum(PigLatinParser.SentenciaDumContext ctx) {
        return new WhileASTPig(
                (ExpresionASTPig) visit(ctx.expresion()),
                (BloqueASTPig) visit(ctx.bloque()),
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitSentenciaFacere(PigLatinParser.SentenciaFacereContext ctx) {
        return new DoWhileASTPig(
                (BloqueASTPig) visit(ctx.bloque()),
                (ExpresionASTPig) visit(ctx.expresion()),
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitSentenciaPer(PigLatinParser.SentenciaPerContext ctx) {
        SentenciaASTPig init = ctx.inicioPer() != null ? (SentenciaASTPig) visit(ctx.inicioPer()) : null;
        ExpresionASTPig cond = ctx.expresion() != null ? (ExpresionASTPig) visit(ctx.expresion()) : null;
        SentenciaASTPig paso = ctx.pasoPer() != null ? (SentenciaASTPig) visit(ctx.pasoPer()) : null;
        BloqueASTPig cuerpo = (BloqueASTPig) visit(ctx.bloque());

        return new ForASTPig(init, cond, paso, cuerpo, linea(ctx), columna(ctx));
    }

    @Override
    public NodoASTPig visitInicioPer(PigLatinParser.InicioPerContext ctx) {
        if (ctx.ESTO() != null) {
            String tipo = ctx.tipo().getText();
            String tipoReferencia = ctx.tipo().IDENTIFICADOR() != null
                    ? ctx.tipo().IDENTIFICADOR().getText()
                    : null;

            return new DeclaracionASTPig(
                    ctx.IDENTIFICADOR().getText(),
                    tipo,
                    tipoReferencia,
                    List.of(),
                    (ExpresionASTPig) visit(ctx.expresion()),
                    linea(ctx),
                    columna(ctx)
            );
        }

        return new AsignacionASTPig(
                (ExpresionASTPig) visit(ctx.acceso()),
                "=",
                (ExpresionASTPig) visit(ctx.expresion()),
                linea(ctx),
                columna(ctx)
        );
    }

    @Override
    public NodoASTPig visitPasoPer(PigLatinParser.PasoPerContext ctx) {
        AccesoASTPig acceso = (AccesoASTPig) visit(ctx.acceso());

        if (ctx.ASIGNACION() != null) {
            return new AsignacionASTPig(
                    acceso,
                    "=",
                    (ExpresionASTPig) visit(ctx.expresion()),
                    linea(ctx),
                    columna(ctx)
            );
        }

        if (ctx.INCREMENTO() != null) {
            return new IncrementoDecrementoASTPig(acceso, "++", linea(ctx), columna(ctx));
        }

        if (ctx.DECREMENTO() != null) {
            return new IncrementoDecrementoASTPig(acceso, "--", linea(ctx), columna(ctx));
        }

        return new ExpresionSentenciaASTPig(acceso, linea(ctx), columna(ctx));
    }

    @Override
    public NodoASTPig visitAcceso(PigLatinParser.AccesoContext ctx) {
        AccesoASTPig acceso = new AccesoASTPig(
                ctx.IDENTIFICADOR().getText(),
                linea(ctx),
                columna(ctx)
        );

        for (PigLatinParser.SufijoContext suf : ctx.sufijo()) {
            if (suf.CORCHETE_IZQ() != null) {
                acceso.agregarPaso(
                        PasoAccesoASTPig.indice((ExpresionASTPig) visit(suf.expresion()))
                );
            } else if (suf.PUNTO() != null) {
                if (suf.PARENTESIS_IZQ() != null) {
                    acceso.agregarPaso(
                            PasoAccesoASTPig.llamada(
                                    suf.IDENTIFICADOR().getText(),
                                    construirArgumentos(suf.listaArgumentos())
                            )
                    );
                } else {
                    acceso.agregarPaso(
                            PasoAccesoASTPig.atributo(suf.IDENTIFICADOR().getText())
                    );
                }
            } else if (suf.PARENTESIS_IZQ() != null) {
                acceso.agregarPaso(
                        PasoAccesoASTPig.invocacionDirecta(construirArgumentos(suf.listaArgumentos()))
                );
            }
        }

        return acceso;
    }

    @Override
    public NodoASTPig visitExpresion(PigLatinParser.ExpresionContext ctx) {
        if (ctx == null) {
            return null;
        }

        if (ctx.PARENTESIS_IZQ() != null && ctx.expresion().size() == 1 && ctx.getChildCount() == 3) {
            return visit(ctx.expresion(0));
        }

        if (ctx.crearObjeto() != null) {
            return visit(ctx.crearObjeto());
        }

        if (ctx.acceso() != null) {
            return visit(ctx.acceso());
        }

        if (ctx.literal() != null) {
            return visit(ctx.literal());
        }

        if ((ctx.NEGACION() != null || ctx.MENOS() != null) && ctx.expresion().size() == 1) {
            return new UnariaASTPig(
                    ctx.getChild(0).getText(),
                    (ExpresionASTPig) visit(ctx.expresion(0)),
                    true,
                    linea(ctx),
                    columna(ctx)
            );
        }

        if (ctx.expresion().size() == 2) {
            return new BinariaASTPig(
                    ctx.getChild(1).getText(),
                    (ExpresionASTPig) visit(ctx.expresion(0)),
                    (ExpresionASTPig) visit(ctx.expresion(1)),
                    linea(ctx),
                    columna(ctx)
            );
        }

        return null;
    }

    @Override
    public NodoASTPig visitLiteral(PigLatinParser.LiteralContext ctx) {
        if (ctx.ENTERO() != null) {
            int valor;
            try {
                valor = Integer.parseInt(ctx.ENTERO().getText());
            } catch (NumberFormatException ex) {
                valor = 0;
            }
            return new LiteralASTPig(valor, "numerus", linea(ctx), columna(ctx));
        }

        if (ctx.DECIMAL() != null) {
            double valor;
            try {
                valor = Double.parseDouble(ctx.DECIMAL().getText());
            } catch (NumberFormatException ex) {
                valor = 0.0;
            }
            return new LiteralASTPig(valor, "decimalis", linea(ctx), columna(ctx));
        }

        if (ctx.CADENA() != null) {
            return new LiteralASTPig(quitarComillasDobles(ctx.CADENA().getText()), "textum", linea(ctx), columna(ctx));
        }

        if (ctx.CARACTER() != null) {
            return new LiteralASTPig(quitarComillasSimples(ctx.CARACTER().getText()), "littera", linea(ctx), columna(ctx));
        }

        if (ctx.VERUM() != null) {
            return new LiteralASTPig(true, "verum", linea(ctx), columna(ctx));
        }

        if (ctx.NULL() != null) {
            return new LiteralASTPig(null, "null", linea(ctx), columna(ctx));
        }

        return new LiteralASTPig(false, "falsus", linea(ctx), columna(ctx));
    }

    private List<SentenciaASTPig> construirSentencias(PigLatinParser.SentenciaContext ctx) {
        List<SentenciaASTPig> resultado = new ArrayList<>();
        if (ctx == null) {
            return resultado;
        }

        if (ctx.declaracionVariable() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.declaracionVariable()));
            return resultado;
        }

        if (ctx.declaracionArreglo() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.declaracionArreglo()));
            return resultado;
        }

        if (ctx.asignacion() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.asignacion()));
            return resultado;
        }

        if (ctx.escritura() != null) {
            PigLatinParser.EscrituraContext esc = ctx.escritura();
            for (PigLatinParser.ExpresionContext exprCtx : esc.expresion()) {
                resultado.add(new EscrituraASTPig((ExpresionASTPig) visit(exprCtx), linea(esc), columna(esc)));
            }
            return resultado;
        }

        if (ctx.lectura() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.lectura()));
            return resultado;
        }

        if (ctx.sentenciaSi() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.sentenciaSi()));
            return resultado;
        }

        if (ctx.sentenciaDum() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.sentenciaDum()));
            return resultado;
        }

        if (ctx.sentenciaFacere() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.sentenciaFacere()));
            return resultado;
        }

        if (ctx.sentenciaPer() != null) {
            resultado.add((SentenciaASTPig) visit(ctx.sentenciaPer()));
            return resultado;
        }

        if (ctx.PERGE() != null) {
            resultado.add(new ContinueASTPig(linea(ctx), columna(ctx)));
            return resultado;
        }

        if (ctx.INTERRUMPE() != null) {
            resultado.add(new BreakASTPig(linea(ctx), columna(ctx)));
            return resultado;
        }

        if (ctx.acceso() != null) {
            AccesoASTPig acceso = (AccesoASTPig) visit(ctx.acceso());
            if (ctx.INCREMENTO() != null) {
                resultado.add(new IncrementoDecrementoASTPig(acceso, "++", linea(ctx), columna(ctx)));
            } else if (ctx.DECREMENTO() != null) {
                resultado.add(new IncrementoDecrementoASTPig(acceso, "--", linea(ctx), columna(ctx)));
            } else {
                resultado.add(new ExpresionSentenciaASTPig(acceso, linea(ctx), columna(ctx)));
            }
        }

        return resultado;
    }

    private List<ExpresionASTPig> construirArgumentos(PigLatinParser.ListaArgumentosContext ctx) {
        List<ExpresionASTPig> argumentos = new ArrayList<>();
        if (ctx == null) {
            return argumentos;
        }
        for (PigLatinParser.ExpresionContext expr : ctx.expresion()) {
            NodoASTPig arg = visit(expr);
            if (arg instanceof ExpresionASTPig) {
                argumentos.add((ExpresionASTPig) arg);
            }
        }
        return argumentos;
    }

    private int linea(ParserRuleContext ctx) {
        return (ctx == null || ctx.getStart() == null) ? 0 : ctx.getStart().getLine();
    }

    private int columna(ParserRuleContext ctx) {
        return (ctx == null || ctx.getStart() == null) ? 0 : ctx.getStart().getCharPositionInLine();
    }

    private String quitarComillasDobles(String texto) {
        if (texto == null || texto.length() < 2) {
            return texto;
        }
        if (texto.startsWith("\"") && texto.endsWith("\"")) {
            texto = texto.substring(1, texto.length() - 1);
        }
        return decodificarEscapes(texto);
    }

    private String quitarComillasSimples(String texto) {
        if (texto == null || texto.length() < 2) {
            return texto;
        }
        if (texto.startsWith("'") && texto.endsWith("'")) {
            texto = texto.substring(1, texto.length() - 1);
        }
        return decodificarEscapes(texto);
    }

    private String decodificarEscapes(String texto) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char actual = texto.charAt(i);
            if (actual != '\\' || i + 1 >= texto.length()) {
                resultado.append(actual);
                continue;
            }
            char siguiente = texto.charAt(++i);
            switch (siguiente) {
                case 'b':
                    resultado.append('\b');
                    break;
                case 't':
                    resultado.append('\t');
                    break;
                case 'n':
                    resultado.append('\n');
                    break;
                case 'f':
                    resultado.append('\f');
                    break;
                case 'r':
                    resultado.append('\r');
                    break;
                case '\"':
                    resultado.append('\"');
                    break;
                case '\'':
                    resultado.append('\'');
                    break;
                case '\\':
                    resultado.append('\\');
                    break;
                case '0':
                    resultado.append('\0');
                    break;
                default:
                    resultado.append('\\');
                    resultado.append(siguiente);
                    break;
            }
        }
        return resultado.toString();
    }
}