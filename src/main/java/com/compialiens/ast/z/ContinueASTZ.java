package com.compialiens.ast.z;

public class ContinueASTZ extends SentenciaASTZ {

    public ContinueASTZ(
            int linea,
            int columna) {

        super(linea, columna);
    }

    @Override
    public String getNombreNodo() {
        return "CONTINUE";
    }
}
