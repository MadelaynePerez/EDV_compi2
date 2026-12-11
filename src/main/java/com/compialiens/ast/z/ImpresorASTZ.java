package com.compialiens.ast.z;

public class ImpresorASTZ {

    public void imprimir(
            NodoASTZ nodo) {

        imprimir(nodo, 0);
    }

    private void imprimir(
            NodoASTZ nodo,
            int nivel) {

        if (nodo == null) {
            return;
        }

        String sangria
                = "  ".repeat(nivel);

        // PROGRAMA

        if (nodo instanceof ProgramaASTZ programa) {

            System.out.println(
                    sangria + "PROGRAMA"
            );

            if (programa.getPaquete() != null && !programa.getPaquete().isBlank()) {
                System.out.println(
                        sangria + "  PAQUETE: " + programa.getPaquete()
                );
            }

            for (String imp : programa.getImportaciones()) {
                System.out.println(
                        sangria + "  IMPORT: " + imp
                );
            }

            imprimir(
                    programa.getClase(),
                    nivel + 1
            );

            return;
        }

        // CLASE

        if (nodo instanceof ClaseASTZ clase) {

            System.out.println(
                    sangria
                    + "CLASE: "
                    + clase.getNombre()
                    + (clase.tienePadre()
                    ? " EXTENDS " + clase.getNombrePadre()
                    : "")
            );

            for (MiembroASTZ miembro
                    : clase.getMiembros()) {

                imprimir(
                        miembro,
                        nivel + 1
                );
            }

            return;
        }

        // ATRIBUTO

        if (nodo instanceof AtributoASTZ atributo) {

            System.out.println(
                    sangria
                    + "ATRIBUTO: "
                    + atributo.getModificadorAcceso()
                    + " "
                    + atributo.getNombre()
                    + " : "
                    + describirTipo(
                            atributo.getTipo(),
                            atributo.getDimensiones()
                    )
            );

            if (atributo.getInicializador() != null) {

                System.out.println(
                        sangria
                        + "  INICIALIZADOR:"
                );

                imprimir(
                        atributo.getInicializador(),
                        nivel + 2
                );
            }

            return;
        }

        // CONSTRUCTOR

        if (nodo instanceof ConstructorASTZ constructor) {

            System.out.println(
                    sangria
                    + "CONSTRUCTOR: "
                    + constructor.getModificadorAcceso()
                    + " "
                    + constructor.getNombre()
            );

            imprimirParametros(
                    constructor.getParametros(),
                    nivel + 1
            );

            imprimir(
                    constructor.getCuerpo(),
                    nivel + 1
            );

            return;
        }

        // METODO

        if (nodo instanceof MetodoASTZ metodo) {

            System.out.println(
                    sangria
                    + "METODO: "
                    + (metodo.isOverrideDeclarado()
                    ? "@Override "
                    : "")
                    + metodo.getModificadorAcceso()
                    + " "
                    + metodo.getNombre()
                    + " -> "
                    + metodo.getTipoRetorno()
            );

            imprimirParametros(
                    metodo.getParametros(),
                    nivel + 1
            );

            imprimir(
                    metodo.getCuerpo(),
                    nivel + 1
            );

            return;
        }

        // BLOQUE

        if (nodo instanceof BloqueASTZ bloque) {

            System.out.println(
                    sangria + "BLOQUE"
            );

            for (SentenciaASTZ sentencia
                    : bloque.getSentencias()) {

                imprimir(
                        sentencia,
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof LlamadaConstructorEspecialASTZ llamada) {

            System.out.println(
                    sangria
                    + "LLAMADA CONSTRUCTOR: "
                    + llamada.getTipo()
            );

            for (ExpresionASTZ argumento
                    : llamada.getArgumentos()) {
                imprimir(argumento, nivel + 1);
            }

            return;
        }

        if (nodo instanceof DeclaracionASTZ declaracion) {

            System.out.println(
                    sangria
                    + "DECLARACION: "
                    + declaracion.getNombre()
                    + " : "
                    + describirTipo(
                            declaracion.getTipo(),
                            declaracion.getDimensiones()
                    )
            );

            if (declaracion.getInicializador() != null) {

                System.out.println(
                        sangria
                        + "  INICIALIZADOR:"
                );

                imprimir(
                        declaracion.getInicializador(),
                        nivel + 2
                );
            }

            return;
        }

        if (nodo instanceof InicializadorListaASTZ lista) {

            System.out.println(
                    sangria + "LISTA"
            );

            for (ExpresionASTZ elemento
                    : lista.getElementos()) {

                imprimir(
                        elemento,
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof LiteralASTZ literal) {

            System.out.println(
                    sangria
                    + "LITERAL: "
                    + literal.getValor()
                    + " : "
                    + literal.getTipo()
            );

            return;
        }

        if (nodo instanceof AccesoASTZ acceso) {

            System.out.println(
                    sangria
                    + "ACCESO: "
                    + acceso.getBase()
            );

            for (PasoAccesoASTZ paso
                    : acceso.getPasos()) {

                switch (paso.getTipo()) {

                    case ATRIBUTO ->
                        System.out.println(
                                sangria
                                + "  ATRIBUTO: "
                                + paso.getNombre()
                        );

                    case INDICE -> {
                        System.out.println(
                                sangria + "  INDICE:"
                        );

                        imprimir(
                                paso.getIndice(),
                                nivel + 2
                        );
                    }

                    case LLAMADA -> {

                        System.out.println(
                                sangria
                                + "  LLAMADA: "
                                + paso.getNombre()
                        );

                        for (ExpresionASTZ argumento
                                : paso.getArgumentos()) {

                            imprimir(
                                    argumento,
                                    nivel + 2
                            );
                        }
                    }
                }
            }

            return;
        }

        if (nodo instanceof BinariaASTZ binaria) {

            System.out.println(
                    sangria
                    + "BINARIA: "
                    + binaria.getOperador()
            );

            imprimir(
                    binaria.getIzquierda(),
                    nivel + 1
            );

            imprimir(
                    binaria.getDerecha(),
                    nivel + 1
            );

            return;
        }

        if (nodo instanceof UnariaASTZ unaria) {

            System.out.println(
                    sangria
                    + "UNARIA: "
                    + unaria.getOperador()
            );

            imprimir(
                    unaria.getExpresion(),
                    nivel + 1
            );

            return;
        }

        if (nodo instanceof TernariaASTZ ternaria) {

            System.out.println(
                    sangria + "TERNARIA"
            );

            System.out.println(
                    sangria + "  CONDICION:"
            );
            imprimir(
                    ternaria.getCondicion(),
                    nivel + 2
            );

            System.out.println(
                    sangria + "  VERDADERO:"
            );
            imprimir(
                    ternaria.getVerdadero(),
                    nivel + 2
            );

            System.out.println(
                    sangria + "  FALSO:"
            );
            imprimir(
                    ternaria.getFalso(),
                    nivel + 2
            );

            return;
        }

        if (nodo instanceof LlamadaASTZ llamada) {

            System.out.println(
                    sangria
                    + "LLAMADA: "
                    + llamada.getNombre()
            );

            for (ExpresionASTZ argumento
                    : llamada.getArgumentos()) {

                imprimir(
                        argumento,
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof NuevoObjetoASTZ nuevo) {

            System.out.println(
                    sangria
                    + "NUEVO_OBJETO: "
                    + nuevo.getTipo()
            );

            for (ExpresionASTZ argumento
                    : nuevo.getArgumentos()) {

                imprimir(
                        argumento,
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof NuevoArregloASTZ nuevo) {

            System.out.println(
                    sangria
                    + "NUEVO_ARREGLO: "
                    + nuevo.getTipoBase()
            );

            for (ExpresionASTZ dimension
                    : nuevo.getDimensiones()) {

                if (dimension == null) {
                    System.out.println(
                            sangria + "  DIMENSION: []"
                    );
                } else {
                    System.out.println(
                            sangria + "  DIMENSION:"
                    );

                    imprimir(
                            dimension,
                            nivel + 2
                    );
                }
            }

            return;
        }

        if (nodo instanceof AsignacionASTZ asignacion) {

            System.out.println(
                    sangria
                    + "ASIGNACION: "
                    + asignacion.getOperador()
            );

            System.out.println(
                    sangria + "  DESTINO:"
            );

            imprimir(
                    asignacion.getDestino(),
                    nivel + 2
            );

            System.out.println(
                    sangria + "  VALOR:"
            );

            imprimir(
                    asignacion.getValor(),
                    nivel + 2
            );

            return;
        }

        if (nodo instanceof IncrementoDecrementoASTZ inc) {

            System.out.println(
                    sangria
                    + "INC_DEC: "
                    + inc.getOperador()
            );

            imprimir(
                    inc.getDestino(),
                    nivel + 1
            );

            return;
        }

        if (nodo instanceof ReturnASTZ retorno) {

            System.out.println(
                    sangria + "RETURN"
            );

            if (retorno.getExpresion() != null) {
                imprimir(
                        retorno.getExpresion(),
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof ExpresionSentenciaASTZ sentencia) {

            System.out.println(
                    sangria + "EXPRESION_SENTENCIA"
            );

            imprimir(
                    sentencia.getExpresion(),
                    nivel + 1
            );

            return;
        }

        if (nodo instanceof ImpresionASTZ impresion) {

            System.out.println(
                    sangria
                    + (impresion.isSaltoLinea()
                    ? "PRINTLN"
                    : "PRINT")
            );

            if (impresion.getExpresion() != null) {
                imprimir(
                        impresion.getExpresion(),
                        nivel + 1
                );
            }

            return;
        }

        if (nodo instanceof IfASTZ sentenciaIf) {

            System.out.println(
                    sangria + "IF"
            );

            int numero = 1;

            for (IfASTZ.RamaIf rama
                    : sentenciaIf.getRamas()) {

                System.out.println(
                        sangria
                        + "  RAMA "
                        + numero
                        + ":"
                );

                System.out.println(
                        sangria
                        + "    CONDICION:"
                );

                imprimir(
                        rama.getCondicion(),
                        nivel + 3
                );

                System.out.println(
                        sangria
                        + "    CUERPO:"
                );

                imprimir(
                        rama.getCuerpo(),
                        nivel + 3
                );

                numero++;
            }

            if (sentenciaIf.getCuerpoElse() != null) {

                System.out.println(
                        sangria + "  ELSE:"
                );

                imprimir(
                        sentenciaIf.getCuerpoElse(),
                        nivel + 2
                );
            }

            return;
        }

        if (nodo instanceof WhileASTZ ciclo) {

            System.out.println(
                    sangria + "WHILE"
            );

            System.out.println(
                    sangria + "  CONDICION:"
            );

            imprimir(
                    ciclo.getCondicion(),
                    nivel + 2
            );

            System.out.println(
                    sangria + "  CUERPO:"
            );

            imprimir(
                    ciclo.getCuerpo(),
                    nivel + 2
            );

            return;
        }

        if (nodo instanceof DoWhileASTZ ciclo) {

            System.out.println(
                    sangria + "DO_WHILE"
            );

            System.out.println(
                    sangria + "  CUERPO:"
            );

            imprimir(
                    ciclo.getCuerpo(),
                    nivel + 2
            );

            System.out.println(
                    sangria + "  CONDICION:"
            );

            imprimir(
                    ciclo.getCondicion(),
                    nivel + 2
            );

            return;
        }

        if (nodo instanceof ForASTZ ciclo) {

            System.out.println(
                    sangria + "FOR"
            );

            if (ciclo.getInicializacion() != null) {

                System.out.println(
                        sangria + "  INICIALIZACION:"
                );

                imprimir(
                        ciclo.getInicializacion(),
                        nivel + 2
                );
            }

            if (ciclo.getCondicion() != null) {

                System.out.println(
                        sangria + "  CONDICION:"
                );

                imprimir(
                        ciclo.getCondicion(),
                        nivel + 2
                );
            }

            if (ciclo.getActualizacion() != null) {

                System.out.println(
                        sangria + "  ACTUALIZACION:"
                );

                imprimir(
                        ciclo.getActualizacion(),
                        nivel + 2
                );
            }

            System.out.println(
                    sangria + "  CUERPO:"
            );

            imprimir(
                    ciclo.getCuerpo(),
                    nivel + 2
            );

            return;
        }

        if (nodo instanceof SwitchASTZ seleccion) {

            System.out.println(
                    sangria + "SWITCH"
            );

            System.out.println(
                    sangria + "  EXPRESION:"
            );

            imprimir(
                    seleccion.getExpresion(),
                    nivel + 2
            );

            for (CasoSwitchASTZ caso
                    : seleccion.getCasos()) {

                imprimir(
                        caso,
                        nivel + 1
                );
            }

            if (!seleccion.getDefecto().isEmpty()) {

                System.out.println(
                        sangria + "  DEFAULT"
                );

                for (SentenciaASTZ sentencia
                        : seleccion.getDefecto()) {

                    imprimir(
                            sentencia,
                            nivel + 2
                    );
                }
            }

            return;
        }

        if (nodo instanceof CasoSwitchASTZ caso) {

            System.out.println(
                    sangria + "CASE"
            );

            System.out.println(
                    sangria + "  VALOR:"
            );

            imprimir(
                    caso.getValor(),
                    nivel + 2
            );

            for (SentenciaASTZ sentencia
                    : caso.getSentencias()) {

                imprimir(
                        sentencia,
                        nivel + 1
                );
            }

            return;
        }

        System.out.println(
                sangria
                + nodo.getNombreNodo()
        );
    }

    private void imprimirParametros(
            java.util.List<ParametroASTZ> parametros,
            int nivel) {

        String sangria
                = "  ".repeat(nivel);

        if (parametros.isEmpty()) {

            System.out.println(
                    sangria + "PARAMETROS: ninguno"
            );

            return;
        }

        System.out.println(
                sangria + "PARAMETROS:"
        );

        for (ParametroASTZ parametro
                : parametros) {

            System.out.println(
                    sangria
                    + "  "
                    + parametro.getNombre()
                    + " : "
                    + describirTipo(
                            parametro.getTipo(),
                            parametro.getDimensiones()
                    )
            );
        }
    }

    private String describirTipo(
            String tipo,
            int dimensiones) {

        StringBuilder sb
                = new StringBuilder(tipo);

        for (int i = 0;
                i < dimensiones;
                i++) {

            sb.append("[]");
        }

        return sb.toString();
    }
}
