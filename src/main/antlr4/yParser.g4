parser grammar yParser;

options {
    tokenVocab = yLexer;
}

@header {
package com.contacto.antlr.y;
}

// --- Raiz del programa en Y? ---
programaY
    : SALTO_LINEA* bloqueEstructurasY? SALTO_LINEA* bloqueFuncionesY SALTO_LINEA* EOF
    ;

bloqueEstructurasY
    : SECCION_ESTRUCTURAS SALTO_LINEA+ (definicionEstructuraY SALTO_LINEA*)*
    ;

definicionEstructuraY
    : ESTRUCTURA IDENTIFICADOR DOS_PUNTOS SALTO_LINEA
      INDENT (campoEstructuraY | SALTO_LINEA)+ DEDENT
    ;

campoEstructuraY
    : tipoY IDENTIFICADOR dimensionFijaY* SALTO_LINEA
    ;

dimensionFijaY
    : CORCHETE_IZQUIERDO ENTERO_LITERAL CORCHETE_DERECHO
    ;

// --- Definicion de funciones ---
bloqueFuncionesY
    : SECCION_FUNCIONES SALTO_LINEA+ (definicionFuncionY SALTO_LINEA*)*
    ;

definicionFuncionY
    : DEFINIR IDENTIFICADOR PARENTESIS_IZQUIERDA listaParametrosY? PARENTESIS_DERECHA
      retornoFuncionY? DOS_PUNTOS SALTO_LINEA+
      INDENT cuerpoFuncionY DEDENT
    ;

retornoFuncionY
    : FLECHA_TIPO tipoY
    ;

listaParametrosY
    : parametroY (COMA parametroY)*
    ;

parametroY
    : tipoPrimitivoY IDENTIFICADOR
    | CORCHETE_IZQUIERDO CORCHETE_DERECHO tipoY IDENTIFICADOR
    | LLAVE_IZQUIERDA LLAVE_DERECHA IDENTIFICADOR IDENTIFICADOR
    ;

cuerpoFuncionY
    : (definicionEstructuraY | sentenciaY | SALTO_LINEA)+
    ;

bloqueIndentadoY
    : SALTO_LINEA+ INDENT (sentenciaY | SALTO_LINEA)+ DEDENT
    ;

// --- Sentencias y estructuras de control ---
sentenciaY
    : declaracionVariableY SALTO_LINEA
    | asignacionY SALTO_LINEA
    | retornoY SALTO_LINEA
    | impresionY SALTO_LINEA
    | lecturaY SALTO_LINEA
    | incrementoDecrementoY SALTO_LINEA
    | accesoY SALTO_LINEA
    | condicionalSiY
    | condicionalElegirY
    | cicloMientrasY
    | cicloHacerMientrasY
    | cicloParaY
    | CONTINUAR SALTO_LINEA
    | ROMPER SALTO_LINEA
    ;

condicionalSiY
    : SI PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA ENTONCES bloqueIndentadoY
      (SINO PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA ENTONCES bloqueIndentadoY)*
      (CONTRARIO bloqueIndentadoY)?
    ;

condicionalElegirY
    : ELEGIR PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA DOS_PUNTOS SALTO_LINEA+
      INDENT casoElegirY+ defectoElegirY? DEDENT
    ;

casoElegirY
    : CASO expresionY DOS_PUNTOS bloqueIndentadoY
    ;

defectoElegirY
    : SIEMPRE DOS_PUNTOS bloqueIndentadoY
    ;

cicloMientrasY
    : MIENTRAS PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA HACER bloqueIndentadoY
    ;

cicloHacerMientrasY
    : HACER DOS_PUNTOS bloqueIndentadoY MIENTRAS PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA SALTO_LINEA
    ;

cicloParaY
    : PARA PARENTESIS_IZQUIERDA
      inicioParaY? PUNTO_Y_COMA
      expresionY? PUNTO_Y_COMA
      pasoParaY?
      PARENTESIS_DERECHA DOS_PUNTOS bloqueIndentadoY
    ;

inicioParaY
    : declaracionVariableY
    | asignacionY
    ;

pasoParaY
    : asignacionY
    | incrementoDecrementoY
    ;

incrementoDecrementoY
    : accesoY (INCREMENTO | DECREMENTO)
    ;

// --- Variables, asignaciones y E/S ---
declaracionVariableY
    : tipoY IDENTIFICADOR dimensionDinamicaY* (ASIGNACION valorInicialY)?
    ;

dimensionDinamicaY
    : CORCHETE_IZQUIERDO expresionY CORCHETE_DERECHO
    ;

valorInicialY
    : expresionY
    | listaLlavesY
    ;

listaLlavesY
    : LLAVE_IZQUIERDA (valorInicialY (COMA valorInicialY)*)? LLAVE_DERECHA
    ;

asignacionY
    : accesoY ASIGNACION expresionY
    ;

retornoY
    : RETORNAR expresionY
    ;

impresionY
    : IMPRIMIR PARENTESIS_IZQUIERDA listaExprY? PARENTESIS_DERECHA
    ;

lecturaY
    : LEER PARENTESIS_IZQUIERDA PARENTESIS_DERECHA
    ;

// --- Accesos y expresiones con precedencia ---
accesoY
    : IDENTIFICADOR sufijoY*
    ;

sufijoY
    : CORCHETE_IZQUIERDO expresionY CORCHETE_DERECHO
    | PUNTO IDENTIFICADOR
    | PARENTESIS_IZQUIERDA listaExprY? PARENTESIS_DERECHA
    ;

listaExprY
    : expresionY (COMA expresionY)*
    ;

expresionY
    : expresionOrY
    ;

expresionOrY
    : expresionAndY (O_LOGICO expresionAndY)*
    ;

expresionAndY
    : expresionIgualdadY (Y_LOGICO expresionIgualdadY)*
    ;

expresionIgualdadY
    : expresionRelacionalY ((IGUAL_IGUAL | DIFERENTE) expresionRelacionalY)*
    ;

expresionRelacionalY
    : expresionAditivaY ((MENOR_QUE | MAYOR_QUE | MENOR_O_IGUAL | MAYOR_O_IGUAL) expresionAditivaY)*
    ;

expresionAditivaY
    : expresionMultiplicativaY ((MAS | MENOS) expresionMultiplicativaY)*
    ;

expresionMultiplicativaY
    : expresionUnariaY ((MULTIPLICACION | DIVISION | MODULO) expresionUnariaY)*
    ;

expresionUnariaY
    : (NEGACION | MENOS) expresionUnariaY
    | expresionPostfijaY
    ;

expresionPostfijaY
    : expresionPrimariaY (INCREMENTO | DECREMENTO)?
    ;

expresionPrimariaY
    : ENTERO_LITERAL
    | DECIMAL_LITERAL
    | CADENA_LITERAL
    | CARACTER_LITERAL
    | VERDADERO
    | FALSO
    | lecturaY
    | accesoY
    | PARENTESIS_IZQUIERDA expresionY PARENTESIS_DERECHA
    ;

tipoY
    : tipoPrimitivoY
    | IDENTIFICADOR
    ;

tipoPrimitivoY
    : TIPO_ENTERO
    | TIPO_FLOTANTE
    | TIPO_CADENA
    | TIPO_CARACTER
    | TIPO_BOOLEANO
    ;