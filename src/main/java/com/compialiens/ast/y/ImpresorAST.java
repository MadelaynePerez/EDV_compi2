package com.compialiens.ast.y;

public class ImpresorAST {

    private ImpresorAST() {
    }

    public static String imprimir(NodoAST raiz) {
        StringBuilder salida = new StringBuilder();
        imprimirNodo(raiz, salida, "", true);
        return salida.toString();
    }

    private static void imprimirNodo(
            NodoAST nodo,
            StringBuilder salida,
            String prefijo,
            boolean ultimo) {

        if (nodo == null) {
            return;
        }

        salida
                .append(prefijo)
                .append(ultimo ? "\\-- " : "|-- ")
                .append(nodo)
                .append(System.lineSeparator());

        for (int i = 0; i < nodo.cantidadHijos(); i++) {
            boolean esUltimo = i == nodo.cantidadHijos() - 1;
            imprimirNodo(
                    nodo.getHijo(i),
                    salida,
                    prefijo + (ultimo ? "    " : "|   "),
                    esUltimo
            );
        }
    }
}
