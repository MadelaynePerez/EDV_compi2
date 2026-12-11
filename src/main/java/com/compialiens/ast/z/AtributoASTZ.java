package com.compialiens.ast.z;

public class AtributoASTZ extends MiembroASTZ {

    private final String nombre;
    private final String tipo;
    private final int dimensiones;
    private final ExpresionASTZ inicializador;
    private final ModificadorAccesoZ modificadorAcceso;

    public AtributoASTZ(
            String nombre,
            String tipo,
            int dimensiones,
            ExpresionASTZ inicializador,
            ModificadorAccesoZ modificadorAcceso,
            int linea,
            int columna) {

        super(linea, columna);

        this.nombre = nombre;
        this.tipo = tipo;
        this.dimensiones = dimensiones;
        this.inicializador = inicializador;
        this.modificadorAcceso = modificadorAcceso == null
                ? ModificadorAccesoZ.DEFAULT
                : modificadorAcceso;
    }

    public AtributoASTZ(
            String nombre,
            String tipo,
            int dimensiones,
            ExpresionASTZ inicializador,
            int linea,
            int columna) {

        this(nombre, tipo, dimensiones, inicializador,
                ModificadorAccesoZ.DEFAULT, linea, columna);
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDimensiones() {
        return dimensiones;
    }

    public ExpresionASTZ getInicializador() {
        return inicializador;
    }

    public ModificadorAccesoZ getModificadorAcceso() {
        return modificadorAcceso;
    }

    @Override
    public String getNombreNodo() {
        return "ATRIBUTO";
    }
}
