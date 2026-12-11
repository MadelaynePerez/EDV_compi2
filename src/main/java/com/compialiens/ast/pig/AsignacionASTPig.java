package com.compialiens.ast.pig;

public class AsignacionASTPig extends SentenciaASTPig {

    private final ExpresionASTPig destino;
    private final String operador;
    private final ExpresionASTPig valor;

    public AsignacionASTPig(
            ExpresionASTPig destino,
            String operador,
            ExpresionASTPig valor,
            int linea,
            int columna) {
        super(linea, columna);
        this.destino = destino;
        this.operador = operador;
        this.valor = valor;
    }

    public ExpresionASTPig getDestino() {
        return destino;
    }

    public String getOperador() {
        return operador;
    }

    public ExpresionASTPig getValor() {
        return valor;
    }

    @Override
    public String generarTexto() {
        return "ASIGNACION: " + destino.generarTexto() + " " + operador + " " + valor.generarTexto();
    }
}
