package com.compialiens.ast.pig;

public class ImportASTPig extends NodoASTPig {

    private final String rutaModulo;
    private final boolean comodin;

    public ImportASTPig(String rutaModulo, boolean comodin, int linea, int columna) {
        super(linea, columna);
        this.rutaModulo = rutaModulo;
        this.comodin = comodin;
    }

    public String getRutaModulo() {
        return rutaModulo;
    }

    public boolean isComodin() {
        return comodin;
    }

    @Override
    public String generarTexto() {
        return "IMPORT: " + rutaModulo + (comodin ? ".*" : "");
    }

    @Override
    public String toString() {
        return generarTexto();
    }
}
