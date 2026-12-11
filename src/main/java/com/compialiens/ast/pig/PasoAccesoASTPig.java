package com.compialiens.ast.pig;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasoAccesoASTPig {

    public enum TipoPaso {
        ATRIBUTO,
        INDICE,
        LLAMADA,
        INVOCACION_DIRECTA
    }

    private final TipoPaso tipo;
    private final String nombre;
    private final ExpresionASTPig indice;
    private final List<ExpresionASTPig> argumentos;

    private PasoAccesoASTPig(
            TipoPaso tipo,
            String nombre,
            ExpresionASTPig indice,
            List<ExpresionASTPig> argumentos) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.indice = indice;
        this.argumentos = argumentos == null ? new ArrayList<>() : new ArrayList<>(argumentos);
    }

    public static PasoAccesoASTPig atributo(String nombre) {
        return new PasoAccesoASTPig(TipoPaso.ATRIBUTO, nombre, null, null);
    }

    public static PasoAccesoASTPig indice(ExpresionASTPig indice) {
        return new PasoAccesoASTPig(TipoPaso.INDICE, null, indice, null);
    }

    public static PasoAccesoASTPig llamada(String nombre, List<ExpresionASTPig> argumentos) {
        return new PasoAccesoASTPig(TipoPaso.LLAMADA, nombre, null, argumentos);
    }

    public static PasoAccesoASTPig invocacionDirecta(List<ExpresionASTPig> argumentos) {
        return new PasoAccesoASTPig(TipoPaso.INVOCACION_DIRECTA, null, null, argumentos);
    }

    public TipoPaso getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public ExpresionASTPig getIndice() {
        return indice;
    }

    public List<ExpresionASTPig> getArgumentos() {
        return Collections.unmodifiableList(argumentos);
    }

    public String generarTexto() {
        return switch (tipo) {
            case ATRIBUTO -> "." + nombre;
            case INDICE -> "[" + (indice == null ? "?" : indice.generarTexto()) + "]";
            case LLAMADA -> "." + nombre + "(" + formatearArgs() + ")";
            case INVOCACION_DIRECTA -> "(" + formatearArgs() + ")";
        };
    }

    private String formatearArgs() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < argumentos.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(argumentos.get(i).generarTexto());
        }
        return sb.toString();
    }
}
