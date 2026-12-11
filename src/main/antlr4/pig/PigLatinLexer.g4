lexer grammar PigLatinLexer;

// --- Estructura del programa ---
IMPORT          : 'import';
VARIABILES      : 'VARIABILES';
MAIOR           : 'MAIOR';
FINIS           : 'FINIS';

// --- Declaraciones y literales especiales ---
ESTO            : 'esto';
SERIES          : 'series';
NOVUS           : 'novus';
NULL            : 'null';

// --- Tipos de datos ---
NUMERUS         : 'numerus';
TEXTUM          : 'textum';
DECIMALIS       : 'decimalis';
LITTERA         : 'littera';
BOOL            : 'bool';

// --- Valores booleanos ---
VERUM           : 'verum';
FALSUS          : 'falsus';

// --- Condicionales y ciclos ---
SI              : 'si';
ALITER          : 'aliter';
DUM             : 'dum';
FACERE          : 'facere';
PER             : 'per';
PERGE           : 'perge';
INTERRUMPE      : 'interrumpe';

// --- Entrada / Salida ---
LECTURA         : '<<';
ESCRITURA       : '>>';

// --- Operadores relacionales ---
IGUAL_IGUAL     : '==';
DIFERENTE       : '!=';
MENOR_IGUAL     : '<=';
MAYOR_IGUAL     : '>=';
ASIGNACION      : '=';
MENOR_QUE       : '<';
MAYOR_QUE       : '>';

// --- Operadores aritméticos ---
INCREMENTO      : '++';
DECREMENTO      : '--';
MAS             : '+';
MENOS           : '-';
MULTIPLICACION  : '*';
DIVISION        : '/';
MODULO          : '%';

// --- Operadores lógicos ---
Y_LOGICO        : '&&';
O_LOGICO        : '||';
NEGACION        : '!';

// --- Delimitadores ---
DOS_PUNTOS      : ':';
PUNTO_COMA      : ';';
PARENTESIS_IZQ  : '(';
PARENTESIS_DER  : ')';
LLAVE_IZQ       : '{';
LLAVE_DER       : '}';
CORCHETE_IZQ    : '[';
CORCHETE_DER    : ']';
COMA            : ',';
PUNTO           : '.';

// --- Literales e identificadores ---
DECIMAL         : [0-9]+ '.' [0-9]+;
ENTERO          : [0-9]+;
CADENA          : '"' (~["\\\r\n] | '\\' .)* '"';

// Atrapa cadenas sin cerrar antes de fin de línea (va DESPUÉS de CADENA)
CADENA_SIN_CERRAR
                : '"' (~["\\\r\n] | '\\' .)*
                ;

CARACTER        : '\'' (~['\\\r\n] | '\\' .) '\'';
IDENTIFICADOR   : [a-zA-Z_][a-zA-Z0-9_]*;

// --- Comentarios y espacios ---
COMENTARIO_LINEA    : '//' ~[\r\n]* -> skip;
COMENTARIO_BLOQUE   : '##' .*? '##' -> skip;
ESPACIOS            : [ \t\r\n]+ -> skip;

// --- Error léxico ---
ERROR_LEXICO    : .;