lexer grammar ZLexer;

// --- Encabezado, paquetes y definicion de clase ---
PACKAGE             : 'package';
IMPORT              : 'import';
PUBLICO             : 'public';
PRIVADO             : 'private';
PROTEGIDO           : 'protected';
CLASE               : 'class';
EXTIENDE            : 'extends';
SOBREESCRIBIR       : '@Override';
ESTE_OBJETO         : 'this';
NUEVO               : 'new';
NULO                : 'null';

// --- Tipos, retorno y valores logicos ---
VACIO               : 'void';
RETORNAR            : 'return';
ENTERO_TIPO         : 'int';
DECIMAL_TIPO        : 'double';
CADENA_TIPO         : 'String';
CARACTER_TIPO       : 'char';
BOOLEANO_TIPO       : 'boolean';
VERDADERO           : 'true';
FALSO               : 'false';

// --- Estructuras de control y bucles ---
SI                  : 'if';
SINO                : 'else';
SEGUN               : 'switch';
CASO                : 'case';
DEFECTO             : 'default';
PARA                : 'for';
MIENTRAS            : 'while';
HACER               : 'do';
ROMPER              : 'break';
CONTINUAR           : 'continue';

// --- Entrada / salida integrada ---
IMPRIMIR_LINEA      : 'println';
IMPRIMIR            : 'print';
LEER_LINEA          : 'readln';

// --- Operadores (dobles y compuestos antes de simples) ---
INCREMENTO          : '++';
DECREMENTO          : '--';
MAS_IGUAL           : '+=';
MENOS_IGUAL         : '-=';
POR_IGUAL           : '*=';
IGUAL_IGUAL         : '==';
DIFERENTE           : '!=';
MAYOR_O_IGUAL       : '>=';
MENOR_O_IGUAL       : '<=';
ASIGNACION          : '=';
MENOR_QUE           : '<';
MAYOR_QUE           : '>';
MAS                 : '+';
MENOS               : '-';
MULTIPLICACION      : '*';
DIVISION            : '/';
MODULO              : '%';
Y_LOGICO            : '&&';
O_LOGICO            : '||';
NEGACION            : '!';
INTERROGACION       : '?';
DOS_PUNTOS          : ':';

// --- Signos de agrupacion y puntuacion ---
PARENTESIS_IZQUIERDA: '(';
PARENTESIS_DERECHA  : ')';
LLAVE_IZQUIERDA     : '{';
LLAVE_DERECHA       : '}';
CORCHETE_IZQUIERDO  : '[';
CORCHETE_DERECHO    : ']';
PUNTO               : '.';
COMA                : ',';
PUNTO_Y_COMA        : ';';

// --- Literales e identificadores de usuario ---
DECIMAL_LITERAL     : [0-9]+ '.' [0-9]+;
ENTERO_LITERAL      : [0-9]+;
CADENA_LITERAL      : '"' ( '\\' . | ~["\\\r\n] )* '"';
CADENA_SIN_CERRAR   : '"' ( '\\' . | ~["\\\r\n] )*;
CARACTER_LITERAL    : '\'' ( '\\' . | ~['\\\r\n] ) '\'';
IDENTIFICADOR       : [a-zA-Z_] [a-zA-Z0-9_]*;

// --- Descarte de comentarios y espacios en blanco ---
COMENTARIO_LINEA    : '//' ~[\r\n]* -> skip;
COMENTARIO_BLOQUE   : '/*' .*? '*/' -> skip;
ESPACIOS            : [ \t\r\n]+ -> skip;

// --- Caracteres no reconocidos ---
ERROR_LEXICO        : .;