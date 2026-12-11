lexer grammar yLexer;

@header {
package com.contacto.antlr.y;
}

tokens {
    INDENT,
    DEDENT
}

@members {
    private final java.util.Queue<Token> colaTokens = new java.util.ArrayDeque<>();
    private final java.util.Stack<Integer> pilaIndentacion = new java.util.Stack<>();
    private Token ultimoTokenUtil = null;

    @Override
    public Token nextToken() {
        if (!colaTokens.isEmpty()) {
            return colaTokens.poll();
        }

        Token actual = super.nextToken();

        if (actual.getType() == EOF && !pilaIndentacion.isEmpty()) {
            while (!pilaIndentacion.isEmpty()) {
                pilaIndentacion.pop();
                colaTokens.add(construirToken(DEDENT, "<DEDENT>", actual));
            }
            colaTokens.add(actual);
            return colaTokens.poll();
        }

        if (actual.getChannel() == Token.DEFAULT_CHANNEL) {
            ultimoTokenUtil = actual;
        }

        return actual;
    }

    private Token construirToken(int tipo, String lexema, Token base) {
        CommonToken t = new CommonToken(tipo, lexema);
        if (base != null) {
            t.setLine(base.getLine());
            t.setCharPositionInLine(base.getCharPositionInLine());
        }
        return t;
    }

    private int medirSangria(String espacios) {
        int conteo = 0;
        for (char caracter : espacios.toCharArray()) {
            conteo += (caracter == '\t') ? 4 : 1;
        }
        return conteo;
    }

    private void actualizarSangria(String espacios) {
        int nivelActual = medirSangria(espacios);
        int nivelAnterior = pilaIndentacion.isEmpty() ? 0 : pilaIndentacion.peek();

        if (nivelActual > nivelAnterior) {
            pilaIndentacion.push(nivelActual);
            colaTokens.add(construirToken(INDENT, "<INDENT>", ultimoTokenUtil));
            return;
        }

        while (!pilaIndentacion.isEmpty() && nivelActual < pilaIndentacion.peek()) {
            pilaIndentacion.pop();
            colaTokens.add(construirToken(DEDENT, "<DEDENT>", ultimoTokenUtil));
        }
    }
}

// --- Encabezados de seccion en Y? ---
SECCION_ESTRUCTURAS : '%estructuras';
SECCION_FUNCIONES   : '%funciones';

// --- Palabras clave del lenguaje ---
ESTRUCTURA          : 'estructura';
DEFINIR             : 'definir';
RETORNAR            : 'retornar';
SI                  : 'si';
ENTONCES            : 'entonces';
SINO                : 'sino';
CONTRARIO           : 'contrario';
ELEGIR              : 'elegir';
CASO                : 'caso';
SIEMPRE             : 'siempre';
PARA                : 'para';
MIENTRAS            : 'mientras';
HACER               : 'hacer';
CONTINUAR           : 'continuar';
ROMPER              : 'romper';

// --- Funciones integradas ---
IMPRIMIR            : 'imprimir';
LEER                : 'leer';

// --- Tipos primitivos y booleanos ---
TIPO_ENTERO         : 'entero';
TIPO_FLOTANTE       : 'flotante';
TIPO_CADENA         : 'cadena';
TIPO_CARACTER       : 'caracter';
TIPO_BOOLEANO       : 'bool';
VERDADERO           : 'verdadero';
FALSO               : 'falso';

// --- Operadores aritmeticos, relacionales y logicos ---
INCREMENTO          : '++';
DECREMENTO          : '--';
MAS                 : '+';
MENOS               : '-';
MULTIPLICACION      : '*';
DIVISION            : '/';
MODULO              : '%';
IGUAL_IGUAL         : '==';
DIFERENTE           : '!=';
MENOR_O_IGUAL       : '<=';
MAYOR_O_IGUAL       : '>=';
MENOR_QUE           : '<';
MAYOR_QUE           : '>';
Y_LOGICO            : '&&';
O_LOGICO            : '||';
NEGACION            : '!';
ASIGNACION          : '=';

// --- Simbolos y delimitadores ---
FLECHA_TIPO         : '->';
DOS_PUNTOS          : ':';
PUNTO_Y_COMA        : ';';
COMA                : ',';
PARENTESIS_IZQUIERDA: '(';
PARENTESIS_DERECHA  : ')';
CORCHETE_IZQUIERDO  : '[';
CORCHETE_DERECHO    : ']';
LLAVE_IZQUIERDA     : '{';
LLAVE_DERECHA       : '}';
PUNTO               : '.';

// --- Literales e identificadores ---
DECIMAL_LITERAL     : [0-9]+ '.' [0-9]+;
ENTERO_LITERAL      : [0-9]+;
CADENA_LITERAL      : '"' ( '\\' . | ~["\\\r\n] )* '"';
CADENA_SIN_CERRAR   : '"' ( '\\' . | ~["\\\r\n] )*;
CARACTER_LITERAL    : '\'' ( '\\' . | ~['\\\r\n] ) '\'';
IDENTIFICADOR       : [a-zA-Z_] [a-zA-Z0-9_]*;

// --- Comentarios y espacios ---
COMENTARIO_LINEA    : '//' ~[\r\n]* -> skip;
COMENTARIO_BLOQUE   : '/*' .*? '*/' -> skip;

SALTO_LINEA
    : ( '\r'? '\n' | '\r' ) [ \t]*
      {
          String raw = getText();
          String sangria = raw.replaceAll("[\\r\\n]", "");
          String soloSalto = raw.substring(0, raw.length() - sangria.length());
          setText(soloSalto);

          int proxChar = _input.LA(1);
          if (proxChar != '\r' && proxChar != '\n' && proxChar != IntStream.EOF) {
              actualizarSangria(sangria);
          }
      }
    ;

ESPACIOS_INTERNOS   : [ \t]+ -> skip;
ERROR_LEXICO        : .;