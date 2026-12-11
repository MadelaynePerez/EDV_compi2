package com.compialiens.ast.y;

import com.contacto.antlr.y.yParser;
import com.contacto.antlr.y.yParserBaseVisitor;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;

public class ASTBuilderVisitor extends yParserBaseVisitor<NodoAST> {

    // PROGRAMA

    @Override
    public NodoAST visitProgramaY(yParser.ProgramaYContext ctx) {

        NodoAST programa = crearNodo(TipoNodoAST.PROGRAMA, null, ctx);

        if (ctx.bloqueEstructurasY() != null) {
            programa.agregarHijo(visit(ctx.bloqueEstructurasY()));
        }

        if (ctx.bloqueFuncionesY() != null) {
            programa.agregarHijo(visit(ctx.bloqueFuncionesY()));
        }

        return programa;
    }

    // BLOQUE DE ESTRUCTURAS

    @Override
    public NodoAST visitBloqueEstructurasY(yParser.BloqueEstructurasYContext ctx) {

        NodoAST seccion = crearNodo(TipoNodoAST.SECCION_ESTRUCTURAS, null, ctx);

        for (yParser.DefinicionEstructuraYContext estructuraCtx : ctx.definicionEstructuraY()) {
            seccion.agregarHijo(visit(estructuraCtx));
        }

        return seccion;
    }

    // DEFINICION DE ESTRUCTURA

    @Override
    public NodoAST visitDefinicionEstructuraY(yParser.DefinicionEstructuraYContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        NodoAST estructura = crearNodo(TipoNodoAST.ESTRUCTURA, nombre, ctx);

        for (yParser.CampoEstructuraYContext campoCtx : ctx.campoEstructuraY()) {
            estructura.agregarHijo(visit(campoCtx));
        }

        return estructura;
    }

    // CAMPO DE ESTRUCTURA

    @Override
    public NodoAST visitCampoEstructuraY(yParser.CampoEstructuraYContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        String tipo = ctx.tipoY().getText();

        NodoAST atributo = crearNodo(
                TipoNodoAST.ATRIBUTO_ESTRUCTURA,
                nombre + " : " + tipo,
                ctx
        );

        for (yParser.DimensionFijaYContext dimCtx : ctx.dimensionFijaY()) {
            NodoAST dimension = crearNodo(TipoNodoAST.DIMENSION, null, dimCtx);
            NodoAST tamanio = crearNodo(
                    TipoNodoAST.LITERAL_ENTERO,
                    dimCtx.ENTERO_LITERAL().getText(),
                    dimCtx
            );
            dimension.agregarHijo(tamanio);
            atributo.agregarHijo(dimension);
        }

        return atributo;
    }

    // BLOQUE DE FUNCIONES

    @Override
    public NodoAST visitBloqueFuncionesY(yParser.BloqueFuncionesYContext ctx) {

        NodoAST seccion = crearNodo(TipoNodoAST.SECCION_FUNCIONES, null, ctx);

        for (yParser.DefinicionFuncionYContext funcionCtx : ctx.definicionFuncionY()) {
            seccion.agregarHijo(visit(funcionCtx));
        }

        return seccion;
    }

    // FUNCION

    @Override
    public NodoAST visitDefinicionFuncionY(yParser.DefinicionFuncionYContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        NodoAST funcion = crearNodo(TipoNodoAST.FUNCION, nombre, ctx);

        // PARAMETROS
        if (ctx.listaParametrosY() != null) {
            for (yParser.ParametroYContext paramCtx : ctx.listaParametrosY().parametroY()) {
                funcion.agregarHijo(visit(paramCtx));
            }
        }

        // TIPO DE RETORNO
        if (ctx.retornoFuncionY() != null) {
            String tipoRetorno = ctx.retornoFuncionY().tipoY().getText();
            NodoAST retorno = crearNodo(
                    TipoNodoAST.TIPO_RETORNO,
                    tipoRetorno,
                    ctx.retornoFuncionY()
            );
            funcion.agregarHijo(retorno);
        }

        // CUERPO DE FUNCION
        if (ctx.cuerpoFuncionY() != null) {
            funcion.agregarHijo(visit(ctx.cuerpoFuncionY()));
        }

        return funcion;
    }

    // PARAMETRO

    @Override
    public NodoAST visitParametroY(yParser.ParametroYContext ctx) {

        // Paso por valor: tipoPrimitivoY IDENTIFICADOR
        if (ctx.tipoPrimitivoY() != null) {
            String tipo = ctx.tipoPrimitivoY().getText();
            String nombre = ctx.IDENTIFICADOR(0).getText();

            NodoAST parametro = crearNodo(TipoNodoAST.PARAMETRO, nombre, ctx);
            parametro.agregarHijo(crearNodo(TipoNodoAST.TIPO_PARAMETRO, tipo, ctx.tipoPrimitivoY()));
            parametro.agregarHijo(crearNodo(TipoNodoAST.MODO_PARAMETRO, "VALOR", ctx));
            return parametro;
        }

        // Paso por referencia arreglo: [] tipoY IDENTIFICADOR
        if (ctx.CORCHETE_IZQUIERDO() != null) {
            String tipo = ctx.tipoY().getText();
            String nombre = ctx.IDENTIFICADOR(0).getText();

            NodoAST parametro = crearNodo(TipoNodoAST.PARAMETRO, nombre, ctx);
            parametro.agregarHijo(crearNodo(TipoNodoAST.TIPO_PARAMETRO, tipo, ctx.tipoY()));
            parametro.agregarHijo(crearNodo(TipoNodoAST.MODO_PARAMETRO, "REFERENCIA_ARREGLO", ctx));
            return parametro;
        }

        // Paso por referencia estructura: {} IDENTIFICADOR IDENTIFICADOR
        String tipo = ctx.IDENTIFICADOR(0).getText();
        String nombre = ctx.IDENTIFICADOR(1).getText();

        NodoAST parametro = crearNodo(TipoNodoAST.PARAMETRO, nombre, ctx);
        parametro.agregarHijo(crearNodo(TipoNodoAST.TIPO_PARAMETRO, tipo, ctx));
        parametro.agregarHijo(crearNodo(TipoNodoAST.MODO_PARAMETRO, "REFERENCIA_ESTRUCTURA", ctx));
        return parametro;
    }

    // CUERPO DE FUNCION Y BLOQUE INDENTADO

    @Override
    public NodoAST visitCuerpoFuncionY(yParser.CuerpoFuncionYContext ctx) {

        NodoAST bloque = crearNodo(TipoNodoAST.BLOQUE, null, ctx);

        for (ParseTree child : ctx.children) {
            if (child instanceof yParser.DefinicionEstructuraYContext estructuraCtx) {
                bloque.agregarHijo(visit(estructuraCtx));
            } else if (child instanceof yParser.SentenciaYContext sentenciaCtx) {
                bloque.agregarHijo(visit(sentenciaCtx));
            }
        }

        return bloque;
    }

    @Override
    public NodoAST visitBloqueIndentadoY(yParser.BloqueIndentadoYContext ctx) {

        NodoAST bloque = crearNodo(TipoNodoAST.BLOQUE, null, ctx);

        for (yParser.SentenciaYContext sentenciaCtx : ctx.sentenciaY()) {
            bloque.agregarHijo(visit(sentenciaCtx));
        }

        return bloque;
    }

    // SENTENCIAS

    @Override
    public NodoAST visitSentenciaY(yParser.SentenciaYContext ctx) {

        if (ctx.declaracionVariableY() != null) {
            return visit(ctx.declaracionVariableY());
        }

        if (ctx.asignacionY() != null) {
            return visit(ctx.asignacionY());
        }

        if (ctx.retornoY() != null) {
            return visit(ctx.retornoY());
        }

        if (ctx.impresionY() != null) {
            return visit(ctx.impresionY());
        }

        if (ctx.lecturaY() != null) {
            return visit(ctx.lecturaY());
        }

        if (ctx.incrementoDecrementoY() != null) {
            return visit(ctx.incrementoDecrementoY());
        }

        if (ctx.accesoY() != null) {
            return visit(ctx.accesoY());
        }

        if (ctx.condicionalSiY() != null) {
            return visit(ctx.condicionalSiY());
        }

        if (ctx.condicionalElegirY() != null) {
            return visit(ctx.condicionalElegirY());
        }

        if (ctx.cicloMientrasY() != null) {
            return visit(ctx.cicloMientrasY());
        }

        if (ctx.cicloHacerMientrasY() != null) {
            return visit(ctx.cicloHacerMientrasY());
        }

        if (ctx.cicloParaY() != null) {
            return visit(ctx.cicloParaY());
        }

        if (ctx.CONTINUAR() != null) {
            return crearNodo(TipoNodoAST.CONTINUE, "continuar", ctx);
        }

        if (ctx.ROMPER() != null) {
            return crearNodo(TipoNodoAST.BREAK, "romper", ctx);
        }

        return null;
    }

    // CONDICIONALES Y CICLOS

    @Override
    public NodoAST visitCondicionalSiY(yParser.CondicionalSiYContext ctx) {

        NodoAST nodoIf = crearNodo(TipoNodoAST.IF, null, ctx);

        // condicion principal (indice 0) y bloque principal (indice 0)
        nodoIf.agregarHijo(visit(ctx.expresionY(0)));
        nodoIf.agregarHijo(visit(ctx.bloqueIndentadoY(0)));

        // ramas SINO(condicion)
        int totalCondiciones = ctx.expresionY().size();
        for (int i = 1; i < totalCondiciones; i++) {
            NodoAST nodoSino = crearNodo(TipoNodoAST.IF, "sino", ctx.expresionY(i));
            nodoSino.agregarHijo(visit(ctx.expresionY(i)));
            nodoSino.agregarHijo(visit(ctx.bloqueIndentadoY(i)));
            nodoIf.agregarHijo(nodoSino);
        }

        // rama CONTRARIO
        if (ctx.CONTRARIO() != null) {
            int ultimoBloque = ctx.bloqueIndentadoY().size() - 1;
            NodoAST nodoElse = crearNodo(
                    TipoNodoAST.ELSE,
                    null,
                    ctx.bloqueIndentadoY(ultimoBloque)
            );
            nodoElse.agregarHijo(visit(ctx.bloqueIndentadoY(ultimoBloque)));
            nodoIf.agregarHijo(nodoElse);
        }

        return nodoIf;
    }

    @Override
    public NodoAST visitCondicionalElegirY(yParser.CondicionalElegirYContext ctx) {

        NodoAST elegir = crearNodo(TipoNodoAST.ELEGIR, null, ctx);

        elegir.agregarHijo(visit(ctx.expresionY()));

        for (yParser.CasoElegirYContext casoCtx : ctx.casoElegirY()) {
            elegir.agregarHijo(visit(casoCtx));
        }

        if (ctx.defectoElegirY() != null) {
            elegir.agregarHijo(visit(ctx.defectoElegirY()));
        }

        return elegir;
    }

    @Override
    public NodoAST visitCasoElegirY(yParser.CasoElegirYContext ctx) {

        NodoAST caso = crearNodo(TipoNodoAST.CASO, null, ctx);
        caso.agregarHijo(visit(ctx.expresionY()));
        caso.agregarHijo(visit(ctx.bloqueIndentadoY()));
        return caso;
    }

    @Override
    public NodoAST visitDefectoElegirY(yParser.DefectoElegirYContext ctx) {

        NodoAST siempre = crearNodo(TipoNodoAST.SIEMPRE, null, ctx);
        siempre.agregarHijo(visit(ctx.bloqueIndentadoY()));
        return siempre;
    }

    @Override
    public NodoAST visitCicloMientrasY(yParser.CicloMientrasYContext ctx) {

        NodoAST nodo = crearNodo(TipoNodoAST.WHILE, null, ctx);
        nodo.agregarHijo(visit(ctx.expresionY()));
        nodo.agregarHijo(visit(ctx.bloqueIndentadoY()));
        return nodo;
    }

    @Override
    public NodoAST visitCicloHacerMientrasY(yParser.CicloHacerMientrasYContext ctx) {

        NodoAST nodo = crearNodo(TipoNodoAST.DO_WHILE, null, ctx);
        nodo.agregarHijo(visit(ctx.bloqueIndentadoY()));
        nodo.agregarHijo(visit(ctx.expresionY()));
        return nodo;
    }

    @Override
    public NodoAST visitCicloParaY(yParser.CicloParaYContext ctx) {

        NodoAST nodoFor = crearNodo(TipoNodoAST.FOR, null, ctx);

        // 1. INICIALIZACION
        NodoAST nodoInicializacion = crearNodo(TipoNodoAST.INICIALIZACION_FOR, null, ctx);
        if (ctx.inicioParaY() != null) {
            nodoInicializacion.agregarHijo(visit(ctx.inicioParaY()));
        }
        nodoFor.agregarHijo(nodoInicializacion);

        // 2. CONDICION
        NodoAST nodoCondicion = crearNodo(TipoNodoAST.CONDICION_FOR, null, ctx);
        if (ctx.expresionY() != null) {
            nodoCondicion.agregarHijo(visit(ctx.expresionY()));
        }
        nodoFor.agregarHijo(nodoCondicion);

        // 3. ACTUALIZACION
        NodoAST nodoActualizacion = crearNodo(TipoNodoAST.ACTUALIZACION_FOR, null, ctx);
        if (ctx.pasoParaY() != null) {
            nodoActualizacion.agregarHijo(visit(ctx.pasoParaY()));
        }
        nodoFor.agregarHijo(nodoActualizacion);

        // 4. CUERPO
        nodoFor.agregarHijo(visit(ctx.bloqueIndentadoY()));

        return nodoFor;
    }

    @Override
    public NodoAST visitInicioParaY(yParser.InicioParaYContext ctx) {

        if (ctx.declaracionVariableY() != null) {
            return visit(ctx.declaracionVariableY());
        }

        if (ctx.asignacionY() != null) {
            return visit(ctx.asignacionY());
        }

        return null;
    }

    @Override
    public NodoAST visitPasoParaY(yParser.PasoParaYContext ctx) {

        if (ctx.asignacionY() != null) {
            return visit(ctx.asignacionY());
        }

        if (ctx.incrementoDecrementoY() != null) {
            return visit(ctx.incrementoDecrementoY());
        }

        return null;
    }

    @Override
    public NodoAST visitIncrementoDecrementoY(yParser.IncrementoDecrementoYContext ctx) {

        boolean incremento = ctx.INCREMENTO() != null;

        NodoAST nodo = crearNodo(
                incremento ? TipoNodoAST.INCREMENTO : TipoNodoAST.DECREMENTO,
                incremento ? "++" : "--",
                ctx
        );

        nodo.agregarHijo(visit(ctx.accesoY()));
        return nodo;
    }

    // VARIABLES, ASIGNACIONES Y E/S

    @Override
    public NodoAST visitDeclaracionVariableY(yParser.DeclaracionVariableYContext ctx) {

        String nombre = ctx.IDENTIFICADOR().getText();
        String tipo = ctx.tipoY().getText();

        TipoNodoAST tipoNodo = ctx.dimensionDinamicaY().isEmpty()
                ? TipoNodoAST.DECLARACION_VARIABLE
                : TipoNodoAST.DECLARACION_ARREGLO;

        NodoAST declaracion = crearNodo(tipoNodo, nombre + " : " + tipo, ctx);

        for (yParser.DimensionDinamicaYContext dimCtx : ctx.dimensionDinamicaY()) {
            NodoAST nodoDimension = crearNodo(TipoNodoAST.DIMENSION, null, dimCtx);
            if (dimCtx.expresionY() != null) {
                nodoDimension.agregarHijo(visit(dimCtx.expresionY()));
            }
            declaracion.agregarHijo(nodoDimension);
        }

        if (ctx.valorInicialY() != null) {
            declaracion.agregarHijo(visit(ctx.valorInicialY()));
        }

        return declaracion;
    }

    @Override
    public NodoAST visitValorInicialY(yParser.ValorInicialYContext ctx) {

        if (ctx.expresionY() != null) {
            return visit(ctx.expresionY());
        }

        if (ctx.listaLlavesY() != null) {
            return visit(ctx.listaLlavesY());
        }

        return null;
    }

    @Override
    public NodoAST visitListaLlavesY(yParser.ListaLlavesYContext ctx) {

        NodoAST lista = crearNodo(TipoNodoAST.INICIALIZADOR_LISTA, null, ctx);

        for (yParser.ValorInicialYContext elemento : ctx.valorInicialY()) {
            lista.agregarHijo(visit(elemento));
        }

        return lista;
    }

    @Override
    public NodoAST visitAsignacionY(yParser.AsignacionYContext ctx) {

        NodoAST asignacion = crearNodo(TipoNodoAST.ASIGNACION, "=", ctx);
        asignacion.agregarHijo(visit(ctx.accesoY()));
        asignacion.agregarHijo(visit(ctx.expresionY()));
        return asignacion;
    }

    @Override
    public NodoAST visitRetornoY(yParser.RetornoYContext ctx) {

        NodoAST retorno = crearNodo(TipoNodoAST.RETORNO, null, ctx);
        if (ctx.expresionY() != null) {
            retorno.agregarHijo(visit(ctx.expresionY()));
        }
        return retorno;
    }

    @Override
    public NodoAST visitImpresionY(yParser.ImpresionYContext ctx) {

        NodoAST imprimir = crearNodo(TipoNodoAST.IMPRIMIR, null, ctx);
        if (ctx.listaExprY() != null) {
            for (yParser.ExpresionYContext arg : ctx.listaExprY().expresionY()) {
                imprimir.agregarHijo(visit(arg));
            }
        }
        return imprimir;
    }

    @Override
    public NodoAST visitLecturaY(yParser.LecturaYContext ctx) {

        return crearNodo(TipoNodoAST.LECTURA, null, ctx);
    }

    // ACCESOS Y EXPRESIONES

    @Override
    public NodoAST visitAccesoY(yParser.AccesoYContext ctx) {

        String baseNombre = ctx.IDENTIFICADOR().getText();
        var sufijos = ctx.sufijoY();

        // Llamada directa a funcion: foo(a, b)
        if (sufijos.size() == 1 && sufijos.get(0).PARENTESIS_IZQUIERDA() != null) {
            NodoAST llamada = crearNodo(TipoNodoAST.LLAMADA_FUNCION, baseNombre, ctx);
            if (sufijos.get(0).listaExprY() != null) {
                for (yParser.ExpresionYContext arg : sufijos.get(0).listaExprY().expresionY()) {
                    llamada.agregarHijo(visit(arg));
                }
            }
            return llamada;
        }

        NodoAST accesoActual = crearNodo(TipoNodoAST.ACCESO_VARIABLE, baseNombre, ctx);

        for (yParser.SufijoYContext sufijo : sufijos) {

            // Acceso a arreglo: [expr]
            if (sufijo.CORCHETE_IZQUIERDO() != null) {
                NodoAST accesoArreglo = crearNodo(TipoNodoAST.ACCESO_ARREGLO, null, sufijo);
                accesoArreglo.agregarHijo(accesoActual);
                accesoArreglo.agregarHijo(visit(sufijo.expresionY()));
                accesoActual = accesoArreglo;
                continue;
            }

            // Acceso a atributo: .campo
            if (sufijo.IDENTIFICADOR() != null) {
                NodoAST accesoAtributo = crearNodo(
                        TipoNodoAST.ACCESO_ATRIBUTO,
                        sufijo.IDENTIFICADOR().getText(),
                        sufijo
                );
                accesoAtributo.agregarHijo(accesoActual);
                accesoActual = accesoAtributo;
                continue;
            }

            // Llamada encadenada: (...)
            if (sufijo.PARENTESIS_IZQUIERDA() != null) {
                NodoAST llamada = crearNodo(TipoNodoAST.LLAMADA_FUNCION, baseNombre, sufijo);
                llamada.agregarHijo(accesoActual);
                if (sufijo.listaExprY() != null) {
                    for (yParser.ExpresionYContext arg : sufijo.listaExprY().expresionY()) {
                        llamada.agregarHijo(visit(arg));
                    }
                }
                accesoActual = llamada;
            }
        }

        return accesoActual;
    }

    @Override
    public NodoAST visitExpresionY(yParser.ExpresionYContext ctx) {
        return visit(ctx.expresionOrY());
    }

    @Override
    public NodoAST visitExpresionOrY(yParser.ExpresionOrYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionAndY(0));

        for (int i = 1; i < ctx.expresionAndY().size(); i++) {
            NodoAST derecho = visit(ctx.expresionAndY(i));
            NodoAST operador = crearNodo(TipoNodoAST.EXPRESION_BINARIA, "||", ctx);
            operador.agregarHijo(izquierdo);
            operador.agregarHijo(derecho);
            izquierdo = operador;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionAndY(yParser.ExpresionAndYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionIgualdadY(0));

        for (int i = 1; i < ctx.expresionIgualdadY().size(); i++) {
            NodoAST derecho = visit(ctx.expresionIgualdadY(i));
            NodoAST operador = crearNodo(TipoNodoAST.EXPRESION_BINARIA, "&&", ctx);
            operador.agregarHijo(izquierdo);
            operador.agregarHijo(derecho);
            izquierdo = operador;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionIgualdadY(yParser.ExpresionIgualdadYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionRelacionalY(0));

        for (int i = 1; i < ctx.expresionRelacionalY().size(); i++) {
            String operador = ctx.getChild((i * 2) - 1).getText();
            NodoAST derecho = visit(ctx.expresionRelacionalY(i));
            NodoAST expresion = crearNodo(TipoNodoAST.EXPRESION_BINARIA, operador, ctx);
            expresion.agregarHijo(izquierdo);
            expresion.agregarHijo(derecho);
            izquierdo = expresion;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionRelacionalY(yParser.ExpresionRelacionalYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionAditivaY(0));

        for (int i = 1; i < ctx.expresionAditivaY().size(); i++) {
            String operador = ctx.getChild((i * 2) - 1).getText();
            NodoAST derecho = visit(ctx.expresionAditivaY(i));
            NodoAST expresion = crearNodo(TipoNodoAST.EXPRESION_BINARIA, operador, ctx);
            expresion.agregarHijo(izquierdo);
            expresion.agregarHijo(derecho);
            izquierdo = expresion;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionAditivaY(yParser.ExpresionAditivaYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionMultiplicativaY(0));

        for (int i = 1; i < ctx.expresionMultiplicativaY().size(); i++) {
            String operador = ctx.getChild((i * 2) - 1).getText();
            NodoAST derecho = visit(ctx.expresionMultiplicativaY(i));
            NodoAST expresion = crearNodo(TipoNodoAST.EXPRESION_BINARIA, operador, ctx);
            expresion.agregarHijo(izquierdo);
            expresion.agregarHijo(derecho);
            izquierdo = expresion;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionMultiplicativaY(yParser.ExpresionMultiplicativaYContext ctx) {

        NodoAST izquierdo = visit(ctx.expresionUnariaY(0));

        for (int i = 1; i < ctx.expresionUnariaY().size(); i++) {
            String operador = ctx.getChild((i * 2) - 1).getText();
            NodoAST derecho = visit(ctx.expresionUnariaY(i));
            NodoAST expresion = crearNodo(TipoNodoAST.EXPRESION_BINARIA, operador, ctx);
            expresion.agregarHijo(izquierdo);
            expresion.agregarHijo(derecho);
            izquierdo = expresion;
        }

        return izquierdo;
    }

    @Override
    public NodoAST visitExpresionUnariaY(yParser.ExpresionUnariaYContext ctx) {

        if (ctx.NEGACION() != null) {
            NodoAST nodo = crearNodo(TipoNodoAST.EXPRESION_UNARIA, "!", ctx);
            nodo.agregarHijo(visit(ctx.expresionUnariaY()));
            return nodo;
        }

        if (ctx.MENOS() != null) {
            NodoAST nodo = crearNodo(TipoNodoAST.EXPRESION_UNARIA, "-", ctx);
            nodo.agregarHijo(visit(ctx.expresionUnariaY()));
            return nodo;
        }

        return visit(ctx.expresionPostfijaY());
    }

    @Override
    public NodoAST visitExpresionPostfijaY(yParser.ExpresionPostfijaYContext ctx) {

        NodoAST primaria = visit(ctx.expresionPrimariaY());

        if (ctx.INCREMENTO() != null) {
            NodoAST inc = crearNodo(TipoNodoAST.INCREMENTO, "++", ctx);
            inc.agregarHijo(primaria);
            return inc;
        }

        if (ctx.DECREMENTO() != null) {
            NodoAST dec = crearNodo(TipoNodoAST.DECREMENTO, "--", ctx);
            dec.agregarHijo(primaria);
            return dec;
        }

        return primaria;
    }

    @Override
    public NodoAST visitExpresionPrimariaY(yParser.ExpresionPrimariaYContext ctx) {

        if (ctx.ENTERO_LITERAL() != null) {
            return crearNodo(TipoNodoAST.LITERAL_ENTERO, ctx.ENTERO_LITERAL().getText(), ctx);
        }

        if (ctx.DECIMAL_LITERAL() != null) {
            return crearNodo(TipoNodoAST.LITERAL_DECIMAL, ctx.DECIMAL_LITERAL().getText(), ctx);
        }

        if (ctx.CADENA_LITERAL() != null) {
            return crearNodo(TipoNodoAST.LITERAL_CADENA, ctx.CADENA_LITERAL().getText(), ctx);
        }

        if (ctx.CARACTER_LITERAL() != null) {
            return crearNodo(TipoNodoAST.LITERAL_CARACTER, ctx.CARACTER_LITERAL().getText(), ctx);
        }

        if (ctx.VERDADERO() != null) {
            return crearNodo(TipoNodoAST.LITERAL_BOOLEANO, ctx.VERDADERO().getText(), ctx);
        }

        if (ctx.FALSO() != null) {
            return crearNodo(TipoNodoAST.LITERAL_BOOLEANO, ctx.FALSO().getText(), ctx);
        }

        if (ctx.lecturaY() != null) {
            return visit(ctx.lecturaY());
        }

        if (ctx.accesoY() != null) {
            return visit(ctx.accesoY());
        }

        if (ctx.expresionY() != null) {
            return visit(ctx.expresionY());
        }

        return null;
    }

    // CREACION DE NODOS

    private NodoAST crearNodo(
            TipoNodoAST tipo,
            String valor,
            ParserRuleContext ctx) {

        int linea = -1;
        int columna = -1;

        if (ctx != null && ctx.getStart() != null) {
            linea = ctx.getStart().getLine();
            columna = ctx.getStart().getCharPositionInLine();
        }

        return new NodoAST(tipo, valor, linea, columna);
    }
}
