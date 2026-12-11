package com.compialiens.ast.z;

import java.util.ArrayList;
import java.util.List;

public class MetodoASTZ extends MiembroASTZ {

    private final String nombre;
    private final String tipoRetorno;
    private final List<ParametroASTZ> parametros;
    private final BloqueASTZ cuerpo;
    private final ModificadorAccesoZ modificadorAcceso;
    private final boolean overrideDeclarado;

    public MetodoASTZ(
            String nombre,
            String tipoRetorno,
            List<ParametroASTZ> parametros,
            BloqueASTZ cuerpo,
            ModificadorAccesoZ modificadorAcceso,
            boolean overrideDeclarado,
            int linea,
            int columna) {

        super(linea, columna);

        this.nombre = nombre;
        this.tipoRetorno = tipoRetorno;

        if (parametros == null) {
            this.parametros = new ArrayList<>();
        } else {
            this.parametros = new ArrayList<>(parametros);
        }

        this.cuerpo = cuerpo;
        this.modificadorAcceso = modificadorAcceso == null
                ? ModificadorAccesoZ.DEFAULT
                : modificadorAcceso;
        this.overrideDeclarado = overrideDeclarado;
    }

    public MetodoASTZ(
            String nombre,
            String tipoRetorno,
            List<ParametroASTZ> parametros,
            BloqueASTZ cuerpo,
            int linea,
            int columna) {

        this(nombre, tipoRetorno, parametros, cuerpo,
                ModificadorAccesoZ.PUBLIC, false, linea, columna);
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoRetorno() {
        return tipoRetorno;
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

    public boolean isOverrideDeclarado() {
        return overrideDeclarado;
    }

    @Override
    public String getNombreNodo() {
        return "METODO";
    }
}
