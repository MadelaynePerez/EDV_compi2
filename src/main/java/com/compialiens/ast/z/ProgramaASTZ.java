package com.compialiens.ast.z;

import java.util.ArrayList;
import java.util.List;

public class ProgramaASTZ extends NodoASTZ {

    private final String paquete;
    private final List<String> importaciones;
    private final ClaseASTZ clase;

    public ProgramaASTZ(
            String paquete,
            List<String> importaciones,
            ClaseASTZ clase,
            int linea,
            int columna) {

        super(linea, columna);
        this.paquete = paquete;
        this.importaciones = importaciones == null
                ? new ArrayList<>()
                : new ArrayList<>(importaciones);
        this.clase = clase;
    }

    public ProgramaASTZ(
            ClaseASTZ clase,
            int linea,
            int columna) {

        this(null, null, clase, linea, columna);
    }

    public String getPaquete() {
        return paquete;
    }

    public List<String> getImportaciones() {
        return importaciones;
    }

    public ClaseASTZ getClase() {
        return clase;
    }

    @Override
    public String getNombreNodo() {
        return "PROGRAMA";
    }
}
