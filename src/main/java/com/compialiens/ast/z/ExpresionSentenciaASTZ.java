package com.compialiens.ast.z;

public class ExpresionSentenciaASTZ extends SentenciaASTZ {

    private final ExpresionASTZ expresion;

    public ExpresionSentenciaASTZ(
            ExpresionASTZ expresion,
            int linea,
            int columna) {

        super(linea, columna);

        this.expresion = expresion;
    }

    public ExpresionASTZ getExpresion() {
        return expresion;
    }

    @Override
    public String getNombreNodo() {
        return "EXPRESION_SENTENCIA";
    }
}
