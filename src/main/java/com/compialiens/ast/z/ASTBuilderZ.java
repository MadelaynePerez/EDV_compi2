package com.compialiens.ast.z;

import java.util.ArrayList;
import java.util.List;
import z.ZParser;
import z.ZParserBaseVisitor;

public class ASTBuilderZ extends ZParserBaseVisitor<NodoASTZ> {

    // PROGRAMA, PAQUETE E IMPORTACIONES

    @Override
    public NodoASTZ visitProgramaZ(
            ZParser.ProgramaZContext ctx) {

        String paquete = null;
        if (ctx.paqueteZ() != null) {
            paquete = ctx.paqueteZ().rutaZ().getText();
        }

        List<String> importaciones = new ArrayList<>();
        for (ZParser.ImportacionZContext imp : ctx.importacionZ()) {
            String ruta = imp.rutaZ().getText();
            if (imp.MULTIPLICACION() != null) {
                ruta += ".*";
            }
            importaciones.add(ruta);
        }

        ClaseASTZ clase = (ClaseASTZ) visit(ctx.claseZ());

        return new ProgramaASTZ(
                paquete,
                importaciones,
                clase,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    // CLASE

    @Override
    public NodoASTZ visitClaseZ(
            ZParser.ClaseZContext ctx) {

        String nombreClase = ctx.IDENTIFICADOR(0).getText();

        String nombrePadre = ctx.EXTIENDE() != null && ctx.IDENTIFICADOR().size() > 1
                ? ctx.IDENTIFICADOR(1).getText()
                : null;

        ClaseASTZ clase = new ClaseASTZ(
                nombreClase,
                nombrePadre,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );

        for (ZParser.MiembroZContext miembro : ctx.miembroZ()) {
            NodoASTZ nodo = visit(miembro);
            if (nodo instanceof MiembroASTZ miembroAST) {
                clase.agregarMiembro(miembroAST);
            }
        }

        return clase;
    }

    // MIEMBRO DE CLASE

    @Override
    public NodoASTZ visitMiembroZ(
            ZParser.MiembroZContext ctx) {

        if (ctx.atributoZ() != null) {
            return visit(ctx.atributoZ());
        }

        if (ctx.constructorZ() != null) {
            return visit(ctx.constructorZ());
        }

        if (ctx.metodoZ() != null) {
            return visit(ctx.metodoZ());
        }

        return null;
    }

    // ATRIBUTO

    @Override
    public NodoASTZ visitAtributoZ(
            ZParser.AtributoZContext ctx) {

        String tipo = ctx.tipoZ().getText();
        String nombre = ctx.IDENTIFICADOR().getText();

        int dimensiones = ctx.corcheteVacio().size()
                + ctx.CORCHETE_IZQUIERDO().size();

        ExpresionASTZ inicializador = null;
        if (ctx.valorZ() != null) {
            inicializador = construirValor(ctx.valorZ());
        }

        ModificadorAccesoZ modificador = construirModificador(ctx.visibilidadZ());

        return new AtributoASTZ(
                nombre,
                tipo,
                dimensiones,
                inicializador,
                modificador,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    // CONSTRUCTOR

    @Override
    public NodoASTZ visitConstructorZ(
            ZParser.ConstructorZContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        List<ParametroASTZ> parametros = construirParametros(ctx.listaParametros());
        BloqueASTZ cuerpo = (BloqueASTZ) visit(ctx.bloqueZ());
        ModificadorAccesoZ modificador = construirModificador(ctx.visibilidadZ());

        return new ConstructorASTZ(
                nombre,
                parametros,
                cuerpo,
                modificador,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    // METODO

    @Override
    public NodoASTZ visitMetodoZ(
            ZParser.MetodoZContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        String tipoRetorno = ctx.tipoRetornoZ().getText();
        List<ParametroASTZ> parametros = construirParametros(ctx.listaParametros());
        BloqueASTZ cuerpo = (BloqueASTZ) visit(ctx.bloqueZ());
        ModificadorAccesoZ modificador = construirModificador(ctx.visibilidadZ());

        return new MetodoASTZ(
                nombre,
                tipoRetorno,
                parametros,
                cuerpo,
                modificador,
                ctx.SOBREESCRIBIR() != null,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    private ModificadorAccesoZ construirModificador(
            ZParser.VisibilidadZContext ctx) {

        if (ctx == null) {
            return ModificadorAccesoZ.DEFAULT;
        }

        if (ctx.PUBLICO() != null) {
            return ModificadorAccesoZ.PUBLIC;
        }

        if (ctx.PRIVADO() != null) {
            return ModificadorAccesoZ.PRIVATE;
        }

        if (ctx.PROTEGIDO() != null) {
            return ModificadorAccesoZ.PROTECTED;
        }

        return ModificadorAccesoZ.DEFAULT;
    }

    // PARAMETROS

    private List<ParametroASTZ> construirParametros(
            ZParser.ListaParametrosContext ctx) {

        List<ParametroASTZ> parametros = new ArrayList<>();

        if (ctx == null) {
            return parametros;
        }

        for (ZParser.ParametroZContext parametro : ctx.parametroZ()) {
            String tipo = parametro.tipoZ().getText();
            String nombre = parametro.IDENTIFICADOR().getText();
            int dimensiones = parametro.corcheteVacio().size();

            parametros.add(new ParametroASTZ(
                    nombre,
                    tipo,
                    dimensiones,
                    parametro.getStart().getLine(),
                    parametro.getStart().getCharPositionInLine()
            ));
        }

        return parametros;
    }

    // BLOQUE Y VALORES

    @Override
    public NodoASTZ visitBloqueZ(
            ZParser.BloqueZContext ctx) {

        BloqueASTZ bloque = new BloqueASTZ(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );

        for (ZParser.SentenciaZContext sentencia : ctx.sentenciaZ()) {
            NodoASTZ nodo = visit(sentencia);
            if (nodo instanceof SentenciaASTZ sentenciaAST) {
                bloque.agregarSentencia(sentenciaAST);
            }
        }

        return bloque;
    }

    private ExpresionASTZ construirValor(
            ZParser.ValorZContext ctx) {

        if (ctx == null) {
            return null;
        }

        if (ctx.expresionZ() != null) {
            return (ExpresionASTZ) visit(ctx.expresionZ());
        }

        if (ctx.listaValoresZ() != null) {
            return (ExpresionASTZ) visit(ctx.listaValoresZ());
        }

        return null;
    }

    @Override
    public NodoASTZ visitListaValoresZ(
            ZParser.ListaValoresZContext ctx) {

        List<ExpresionASTZ> elementos = new ArrayList<>();

        for (ZParser.ValorZContext valor : ctx.valorZ()) {
            ExpresionASTZ elemento = construirValor(valor);
            if (elemento != null) {
                elementos.add(elemento);
            }
        }

        return new InicializadorListaASTZ(
                elementos,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    // DECLARACION LOCAL

    @Override
    public NodoASTZ visitVariableLocalZ(
            ZParser.VariableLocalZContext ctx) {

        String tipo = ctx.tipoZ().getText();
        String nombre = ctx.IDENTIFICADOR().getText();

        int dimensiones = ctx.corcheteVacio().size()
                + ctx.CORCHETE_IZQUIERDO().size();

        ExpresionASTZ inicializador = null;
        if (ctx.valorZ() != null) {
            inicializador = construirValor(ctx.valorZ());
        }

        return new DeclaracionASTZ(
                nombre,
                tipo,
                dimensiones,
                inicializador,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    // SENTENCIAS

    @Override
    public NodoASTZ visitSentenciaZ(
            ZParser.SentenciaZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (ctx.bloqueZ() != null) {
            return visit(ctx.bloqueZ());
        }

        if (ctx.variableLocalZ() != null) {
            return visit(ctx.variableLocalZ());
        }

        if (ctx.condicionalIfZ() != null) {
            return visit(ctx.condicionalIfZ());
        }

        if (ctx.condicionalSwitchZ() != null) {
            return visit(ctx.condicionalSwitchZ());
        }

        if (ctx.cicloForZ() != null) {
            return visit(ctx.cicloForZ());
        }

        if (ctx.cicloWhileZ() != null) {
            return visit(ctx.cicloWhileZ());
        }

        if (ctx.cicloDoWhileZ() != null) {
            return visit(ctx.cicloDoWhileZ());
        }

        if (ctx.RETORNAR() != null) {
            ExpresionASTZ expresion = ctx.expresionZ() != null
                    ? (ExpresionASTZ) visit(ctx.expresionZ())
                    : null;
            return new ReturnASTZ(expresion, linea, columna);
        }

        if (ctx.ROMPER() != null) {
            return new BreakASTZ(linea, columna);
        }

        if (ctx.CONTINUAR() != null) {
            return new ContinueASTZ(linea, columna);
        }

        if (ctx.llamadaSistemaZ() != null) {
            return convertirLlamadaSistemaASentencia(ctx.llamadaSistemaZ());
        }

        if (ctx.expresionZ() != null) {
            LlamadaConstructorEspecialASTZ llamadaEsp = intentarExtraerConstructorEspecial(ctx.expresionZ());
            if (llamadaEsp != null) {
                return llamadaEsp;
            }

            NodoASTZ nodoExpr = visit(ctx.expresionZ());
            return convertirNodoASentencia(nodoExpr, linea, columna);
        }

        return null;
    }

    private SentenciaASTZ convertirLlamadaSistemaASentencia(
            ZParser.LlamadaSistemaZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (ctx.IMPRIMIR_LINEA() != null || ctx.IMPRIMIR() != null) {
            ExpresionASTZ expr = ctx.expresionZ() != null
                    ? (ExpresionASTZ) visit(ctx.expresionZ())
                    : null;
            boolean saltoLinea = ctx.IMPRIMIR_LINEA() != null;
            return new ImpresionASTZ(expr, saltoLinea, linea, columna);
        }

        ExpresionASTZ llamada = (ExpresionASTZ) visit(ctx);
        return new ExpresionSentenciaASTZ(llamada, linea, columna);
    }

    private SentenciaASTZ convertirNodoASentencia(
            NodoASTZ nodo,
            int linea,
            int columna) {

        if (nodo instanceof SentenciaASTZ sentencia) {
            return sentencia;
        }

        if (nodo instanceof UnariaASTZ unaria
                && ("++".equals(unaria.getOperador()) || "--".equals(unaria.getOperador()))) {
            return new IncrementoDecrementoASTZ(
                    unaria.getExpresion(),
                    unaria.getOperador(),
                    unaria.getLinea(),
                    unaria.getColumna()
            );
        }

        if (nodo instanceof ExpresionASTZ expresion) {
            return new ExpresionSentenciaASTZ(expresion, linea, columna);
        }

        return null;
    }

    private LlamadaConstructorEspecialASTZ intentarExtraerConstructorEspecial(
            ZParser.ExpresionZContext ctx) {

        if (ctx.accesoZ() == null) {
            return null;
        }

        ZParser.AccesoZContext acc = ctx.accesoZ();
        if (acc.sufijoElemento().size() != 1) {
            return null;
        }

        ZParser.SufijoElementoContext sufijo = acc.sufijoElemento(0);
        if (sufijo.PARENTESIS_IZQUIERDA() == null || sufijo.PUNTO() != null) {
            return null;
        }

        String base = acc.ESTE_OBJETO() != null
                ? acc.ESTE_OBJETO().getText()
                : acc.IDENTIFICADOR().getText();

        if ("this".equals(base)) {
            return new LlamadaConstructorEspecialASTZ(
                    LlamadaConstructorEspecialASTZ.Tipo.THIS,
                    construirArgumentos(sufijo.listaExprZ()),
                    acc.getStart().getLine(),
                    acc.getStart().getCharPositionInLine()
            );
        }

        if ("super".equals(base)) {
            return new LlamadaConstructorEspecialASTZ(
                    LlamadaConstructorEspecialASTZ.Tipo.SUPER,
                    construirArgumentos(sufijo.listaExprZ()),
                    acc.getStart().getLine(),
                    acc.getStart().getCharPositionInLine()
            );
        }

        return null;
    }

    // CONDICIONALES Y CICLOS

    @Override
    public NodoASTZ visitCondicionalIfZ(
            ZParser.CondicionalIfZContext ctx) {

        List<IfASTZ.RamaIf> ramas = new ArrayList<>();
        List<ZParser.ExpresionZContext> condiciones = ctx.expresionZ();
        List<ZParser.CuerpoZContext> cuerpos = ctx.cuerpoZ();

        for (int i = 0; i < condiciones.size(); i++) {
            ExpresionASTZ condicion = (ExpresionASTZ) visit(condiciones.get(i));
            SentenciaASTZ cuerpo = construirCuerpo(cuerpos.get(i));
            ramas.add(new IfASTZ.RamaIf(condicion, cuerpo));
        }

        SentenciaASTZ cuerpoElse = null;
        if (cuerpos.size() > condiciones.size()) {
            cuerpoElse = construirCuerpo(cuerpos.get(cuerpos.size() - 1));
        }

        return new IfASTZ(
                ramas,
                cuerpoElse,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    @Override
    public NodoASTZ visitCondicionalSwitchZ(
            ZParser.CondicionalSwitchZContext ctx) {

        ExpresionASTZ expresion = (ExpresionASTZ) visit(ctx.expresionZ());
        List<CasoSwitchASTZ> casos = new ArrayList<>();

        for (ZParser.CasoSwitchZContext caso : ctx.casoSwitchZ()) {
            ExpresionASTZ valor = (ExpresionASTZ) visit(caso.expresionZ());
            List<SentenciaASTZ> sentencias = new ArrayList<>();

            for (ZParser.SentenciaZContext sentencia : caso.sentenciaZ()) {
                NodoASTZ nodo = visit(sentencia);
                if (nodo instanceof SentenciaASTZ sentenciaAST) {
                    sentencias.add(sentenciaAST);
                }
            }

            casos.add(new CasoSwitchASTZ(
                    valor,
                    sentencias,
                    caso.getStart().getLine(),
                    caso.getStart().getCharPositionInLine()
            ));
        }

        List<SentenciaASTZ> defecto = new ArrayList<>();
        if (ctx.defectoSwitchZ() != null) {
            for (ZParser.SentenciaZContext sentencia : ctx.defectoSwitchZ().sentenciaZ()) {
                NodoASTZ nodo = visit(sentencia);
                if (nodo instanceof SentenciaASTZ sentenciaAST) {
                    defecto.add(sentenciaAST);
                }
            }
        }

        return new SwitchASTZ(
                expresion,
                casos,
                defecto,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    @Override
    public NodoASTZ visitCicloForZ(
            ZParser.CicloForZContext ctx) {

        NodoASTZ inicializacion = ctx.inicioForZ() != null
                ? visit(ctx.inicioForZ())
                : null;

        ExpresionASTZ condicion = ctx.expresionZ() != null
                ? (ExpresionASTZ) visit(ctx.expresionZ())
                : null;

        NodoASTZ actualizacion = ctx.pasoForZ() != null
                ? visit(ctx.pasoForZ())
                : null;

        SentenciaASTZ cuerpo = construirCuerpo(ctx.cuerpoZ());

        return new ForASTZ(
                inicializacion,
                condicion,
                actualizacion,
                cuerpo,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    @Override
    public NodoASTZ visitInicioForZ(
            ZParser.InicioForZContext ctx) {

        if (ctx.tipoZ() != null) {
            String tipo = ctx.tipoZ().getText();
            String nombre = ctx.IDENTIFICADOR().getText();
            ExpresionASTZ valor = (ExpresionASTZ) visit(ctx.expresionZ());

            return new DeclaracionASTZ(
                    nombre,
                    tipo,
                    0,
                    valor,
                    ctx.getStart().getLine(),
                    ctx.getStart().getCharPositionInLine()
            );
        }

        if (ctx.listaExprZ() != null) {
            return construirListaSentenciasFor(ctx.listaExprZ());
        }

        return null;
    }

    @Override
    public NodoASTZ visitPasoForZ(
            ZParser.PasoForZContext ctx) {

        if (ctx.listaExprZ() != null) {
            return construirListaSentenciasFor(ctx.listaExprZ());
        }

        return null;
    }

    private NodoASTZ construirListaSentenciasFor(
            ZParser.ListaExprZContext ctx) {

        List<ZParser.ExpresionZContext> exprs = ctx.expresionZ();
        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (exprs.size() == 1) {
            NodoASTZ nodo = visit(exprs.get(0));
            return convertirNodoASentencia(nodo, linea, columna);
        }

        BloqueASTZ bloque = new BloqueASTZ(linea, columna);
        for (ZParser.ExpresionZContext expr : exprs) {
            NodoASTZ nodo = visit(expr);
            SentenciaASTZ sent = convertirNodoASentencia(
                    nodo,
                    expr.getStart().getLine(),
                    expr.getStart().getCharPositionInLine()
            );
            if (sent != null) {
                bloque.agregarSentencia(sent);
            }
        }
        return bloque;
    }

    @Override
    public NodoASTZ visitCicloWhileZ(
            ZParser.CicloWhileZContext ctx) {

        ExpresionASTZ condicion = (ExpresionASTZ) visit(ctx.expresionZ());
        SentenciaASTZ cuerpo = construirCuerpo(ctx.cuerpoZ());

        return new WhileASTZ(
                condicion,
                cuerpo,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    @Override
    public NodoASTZ visitCicloDoWhileZ(
            ZParser.CicloDoWhileZContext ctx) {

        SentenciaASTZ cuerpo = construirCuerpo(ctx.cuerpoZ());
        ExpresionASTZ condicion = (ExpresionASTZ) visit(ctx.expresionZ());

        return new DoWhileASTZ(
                cuerpo,
                condicion,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    private SentenciaASTZ construirCuerpo(
            ZParser.CuerpoZContext ctx) {

        if (ctx == null) {
            return null;
        }

        if (ctx.bloqueZ() != null) {
            return (SentenciaASTZ) visit(ctx.bloqueZ());
        }

        if (ctx.sentenciaZ() != null) {
            return (SentenciaASTZ) visit(ctx.sentenciaZ());
        }

        return null;
    }

    // LLAMADAS DEL SISTEMA, ACCESOS E INSTANCIAS

    @Override
    public NodoASTZ visitLlamadaSistemaZ(
            ZParser.LlamadaSistemaZContext ctx) {

        String nombre;
        if (ctx.IMPRIMIR_LINEA() != null) {
            nombre = ctx.IMPRIMIR_LINEA().getText();
        } else if (ctx.IMPRIMIR() != null) {
            nombre = ctx.IMPRIMIR().getText();
        } else {
            nombre = ctx.LEER_LINEA().getText();
        }

        List<ExpresionASTZ> argumentos = new ArrayList<>();
        if (ctx.expresionZ() != null) {
            argumentos.add((ExpresionASTZ) visit(ctx.expresionZ()));
        }

        return new LlamadaASTZ(
                nombre,
                argumentos,
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    @Override
    public NodoASTZ visitAccesoZ(
            ZParser.AccesoZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        String base = ctx.ESTE_OBJETO() != null
                ? ctx.ESTE_OBJETO().getText()
                : ctx.IDENTIFICADOR().getText();

        List<ZParser.SufijoElementoContext> sufijos = ctx.sufijoElemento();

        if (ctx.IDENTIFICADOR() != null
                && sufijos.size() == 1
                && sufijos.get(0).PARENTESIS_IZQUIERDA() != null
                && sufijos.get(0).PUNTO() == null) {

            List<ExpresionASTZ> argumentos = construirArgumentos(sufijos.get(0).listaExprZ());
            return new LlamadaASTZ(base, argumentos, linea, columna);
        }

        AccesoASTZ acceso = new AccesoASTZ(base, linea, columna);

        for (ZParser.SufijoElementoContext sufijo : sufijos) {

            if (sufijo.CORCHETE_IZQUIERDO() != null) {
                ExpresionASTZ indice = (ExpresionASTZ) visit(sufijo.expresionZ());
                acceso.agregarPaso(PasoAccesoASTZ.indice(indice));
                continue;
            }

            if (sufijo.PUNTO() == null && sufijo.PARENTESIS_IZQUIERDA() != null) {
                List<ExpresionASTZ> argumentos = construirArgumentos(sufijo.listaExprZ());
                acceso.agregarPaso(PasoAccesoASTZ.llamada(base, argumentos));
                continue;
            }

            String nombre = sufijo.IDENTIFICADOR().getText();

            if (sufijo.PARENTESIS_IZQUIERDA() != null) {
                List<ExpresionASTZ> argumentos = construirArgumentos(sufijo.listaExprZ());
                acceso.agregarPaso(PasoAccesoASTZ.llamada(nombre, argumentos));
                continue;
            }

            acceso.agregarPaso(PasoAccesoASTZ.atributo(nombre));
        }

        return acceso;
    }

    @Override
    public NodoASTZ visitNuevoElementoZ(
            ZParser.NuevoElementoZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (ctx.tipoZ() != null) {
            String tipo = ctx.tipoZ().getText();
            List<ExpresionASTZ> dimensiones = new ArrayList<>();

            for (ZParser.ExpresionZContext exprDim : ctx.expresionZ()) {
                dimensiones.add((ExpresionASTZ) visit(exprDim));
            }
            for (int i = 0; i < ctx.corcheteVacio().size(); i++) {
                dimensiones.add(null);
            }

            return new NuevoArregloASTZ(tipo, dimensiones, linea, columna);
        }

        String tipo = ctx.IDENTIFICADOR().getText();
        List<ExpresionASTZ> argumentos = construirArgumentos(ctx.listaExprZ());

        return new NuevoObjetoASTZ(tipo, argumentos, linea, columna);
    }

    private List<ExpresionASTZ> construirArgumentos(
            ZParser.ListaExprZContext ctx) {

        List<ExpresionASTZ> argumentos = new ArrayList<>();

        if (ctx == null) {
            return argumentos;
        }

        for (ZParser.ExpresionZContext expresion : ctx.expresionZ()) {
            NodoASTZ nodo = visit(expresion);
            if (nodo instanceof ExpresionASTZ expresionAST) {
                argumentos.add(expresionAST);
            }
        }

        return argumentos;
    }

    // EXPRESIONES Y LITERALES

    @Override
    public NodoASTZ visitExpresionZ(
            ZParser.ExpresionZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (ctx.PARENTESIS_IZQUIERDA() != null) {
            return visit(ctx.expresionZ(0));
        }

        if (ctx.nuevoElementoZ() != null) {
            return visit(ctx.nuevoElementoZ());
        }

        if (ctx.llamadaSistemaZ() != null) {
            return visit(ctx.llamadaSistemaZ());
        }

        if (ctx.accesoZ() != null) {
            return visit(ctx.accesoZ());
        }

        if (ctx.literalElementoZ() != null) {
            return visit(ctx.literalElementoZ());
        }

        if (ctx.expresionZ().size() == 1) {
            ExpresionASTZ operando = (ExpresionASTZ) visit(ctx.expresionZ(0));
            boolean postfijo = ctx.getChild(0) instanceof ZParser.ExpresionZContext;

            String operador;
            if (ctx.NEGACION() != null) {
                operador = ctx.NEGACION().getText();
            } else if (ctx.MENOS() != null) {
                operador = ctx.MENOS().getText();
            } else if (ctx.INCREMENTO() != null) {
                operador = ctx.INCREMENTO().getText();
            } else {
                operador = ctx.DECREMENTO().getText();
            }

            return new UnariaASTZ(operador, operando, postfijo, linea, columna);
        }

        if (ctx.INTERROGACION() != null && ctx.expresionZ().size() == 3) {
            ExpresionASTZ condicion = (ExpresionASTZ) visit(ctx.expresionZ(0));
            ExpresionASTZ verdadero = (ExpresionASTZ) visit(ctx.expresionZ(1));
            ExpresionASTZ falso = (ExpresionASTZ) visit(ctx.expresionZ(2));

            return new TernariaASTZ(condicion, verdadero, falso, linea, columna);
        }

        if (ctx.expresionZ().size() == 2) {
            ExpresionASTZ izquierda = (ExpresionASTZ) visit(ctx.expresionZ(0));
            ExpresionASTZ derecha = (ExpresionASTZ) visit(ctx.expresionZ(1));
            String operador = ctx.getChild(1).getText();

            if (ctx.ASIGNACION() != null
                    || ctx.MAS_IGUAL() != null
                    || ctx.MENOS_IGUAL() != null
                    || ctx.POR_IGUAL() != null) {

                return new AsignacionASTZ(izquierda, operador, derecha, linea, columna);
            }

            return new BinariaASTZ(izquierda, operador, derecha, linea, columna);
        }

        return null;
    }

    @Override
    public NodoASTZ visitLiteralElementoZ(
            ZParser.LiteralElementoZContext ctx) {

        int linea = ctx.getStart().getLine();
        int columna = ctx.getStart().getCharPositionInLine();

        if (ctx.ENTERO_LITERAL() != null) {
            return new LiteralASTZ(
                    Integer.parseInt(ctx.ENTERO_LITERAL().getText()),
                    "int",
                    linea,
                    columna
            );
        }

        if (ctx.DECIMAL_LITERAL() != null) {
            return new LiteralASTZ(
                    Double.parseDouble(ctx.DECIMAL_LITERAL().getText()),
                    "double",
                    linea,
                    columna
            );
        }

        if (ctx.CADENA_LITERAL() != null) {
            String texto = ctx.CADENA_LITERAL().getText();
            if (texto.length() >= 2) {
                texto = texto.substring(1, texto.length() - 1);
            }
            return new LiteralASTZ(texto, "String", linea, columna);
        }

        if (ctx.CARACTER_LITERAL() != null) {
            String texto = ctx.CARACTER_LITERAL().getText();
            char valor = texto.length() >= 3 ? texto.charAt(1) : ' ';
            return new LiteralASTZ(valor, "char", linea, columna);
        }

        if (ctx.VERDADERO() != null) {
            return new LiteralASTZ(true, "boolean", linea, columna);
        }

        if (ctx.FALSO() != null) {
            return new LiteralASTZ(false, "boolean", linea, columna);
        }

        if (ctx.NULO() != null) {
            return new LiteralASTZ(null, "null", linea, columna);
        }

        return null;
    }
}
