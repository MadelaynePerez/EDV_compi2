package com.compialiens.ast.z;

import java.util.ArrayList;
import java.util.List;

public class ConstructorASTZ extends MiembroASTZ {

    private final String nombre;
    private final List<ParametroASTZ> parametros;
    private final BloqueASTZ cuerpo;
    private final ModificadorAccesoZ modificadorAcceso;

    public ConstructorASTZ(
            String nombre,
            List<ParametroASTZ> parametros,
            BloqueASTZ cuerpo,
            ModificadorAccesoZ modificadorAcceso,
            int linea,
            int columna) {

        super(linea, columna);

        this.nombre = nombre;

        if (parametros == null) {
            this.parametros = new ArrayList<>();
        } else {
            this.parametros = new ArrayList<>(parametros);
        }

        this.cuerpo = cuerpo;
        this.modificadorAcceso = modificadorAcceso == null
                ? ModificadorAccesoZ.DEFAULT
                : modificadorAcceso;
    }

    public ConstructorASTZ(
            String nombre,
            List<ParametroASTZ> parametros,
            BloqueASTZ cuerpo,
            int linea,
            int columna) {

        this(nombre, parametros, cuerpo, ModificadorAccesoZ.PUBLIC,
                linea, columna);
    }

    public String getNombre() {
        return nombre;
    }

    public List<ParametroASTZ> getParametros() {
        return parametros;
    }

    public BloqueASTZ getCuerpo() {
        return cuerpo;
    }

    public ModificadorAccesoZ getModificadorAcceso() {
        return modificadorAcceso;
    }

    @Override
    public String getNombreNodo() {
        return "CONSTRUCTOR";
    }
}
