parser grammar PigLatinParser;

options {
    tokenVocab = PigLatinLexer;
}

// ==========================================
// ESTRUCTURA GENERAL
// ==========================================

programa
    : importacion* seccionVariables? seccionPrincipal EOF
    ;

importacion
    : IMPORT rutaModulo
    ;

rutaModulo
    : IDENTIFICADOR (PUNTO IDENTIFICADOR)* (PUNTO MULTIPLICACION)?
    ;

seccionVariables
    : VARIABILES MAYOR_QUE declaracion*
    ;

seccionPrincipal
    : MAIOR MAYOR_QUE sentencia* FINIS PUNTO_COMA
    ;

// ==========================================
// DECLARACIONES Y TIPOS
// ==========================================

declaracion
    : declaracionVariable
    | declaracionArreglo
    ;

declaracionVariable
    : ESTO IDENTIFICADOR DOS_PUNTOS
      (
          tipo valorInicial?
        | crearObjeto (DOS_PUNTOS IDENTIFICADOR)?
        | NULL DOS_PUNTOS IDENTIFICADOR
      )
      PUNTO_COMA
    ;

valorInicial
    : expresion
    | listaLlaves
    ;

declaracionArreglo
    : SERIES IDENTIFICADOR (CORCHETE_IZQ ENTERO CORCHETE_DER)+ DOS_PUNTOS tipo listaLlaves? PUNTO_COMA
    ;

listaLlaves
    : LLAVE_IZQ (elementoLlave (COMA elementoLlave)*)? LLAVE_DER
    ;

elementoLlave
    : expresion
    | listaLlaves
    ;

tipo
    : NUMERUS
    | TEXTUM
    | DECIMALIS
    | LITTERA
    | BOOL
    | IDENTIFICADOR
    ;

crearObjeto
    : NOVUS IDENTIFICADOR PARENTESIS_IZQ listaArgumentos? PARENTESIS_DER
    ;

// ==========================================
// SENTENCIAS
// ==========================================

sentencia
    : declaracionVariable
    | declaracionArreglo
    | asignacion
    | escritura
    | lectura
    | sentenciaSi
    | sentenciaDum
    | sentenciaFacere
    | sentenciaPer
    | PERGE PUNTO_COMA
    | INTERRUMPE PUNTO_COMA
    | acceso (INCREMENTO | DECREMENTO)? PUNTO_COMA
    ;

bloque
    : LLAVE_IZQ sentencia* LLAVE_DER
    ;

asignacion
    : acceso ASIGNACION expresion PUNTO_COMA
    ;

escritura
    : (ESCRITURA expresion)+ PUNTO_COMA
    ;

lectura
    : acceso? LECTURA PUNTO_COMA
    ;

sentenciaSi
    : SI PARENTESIS_IZQ expresion PARENTESIS_DER bloque
      (ALITER PARENTESIS_IZQ expresion PARENTESIS_DER bloque)*
      (ALITER bloque)?
    ;

sentenciaDum
    : DUM PARENTESIS_IZQ expresion PARENTESIS_DER bloque
    ;

sentenciaFacere
    : FACERE bloque DUM PARENTESIS_IZQ expresion PARENTESIS_DER PUNTO_COMA
    ;

sentenciaPer
    : PER PARENTESIS_IZQ
      inicioPer? PUNTO_COMA
      expresion? PUNTO_COMA
      pasoPer?
      PARENTESIS_DER bloque
    ;

inicioPer
    : ESTO IDENTIFICADOR DOS_PUNTOS tipo expresion
    | acceso ASIGNACION expresion
    ;

pasoPer
    : acceso ASIGNACION expresion
    | acceso (INCREMENTO | DECREMENTO)?
    ;

// ==========================================
// ACCESOS Y EXPRESIONES (MAYOR A MENOR PRECEDENCIA)
// ==========================================

acceso
    : IDENTIFICADOR sufijo*
    ;

sufijo
    : CORCHETE_IZQ expresion CORCHETE_DER
    | PUNTO IDENTIFICADOR (PARENTESIS_IZQ listaArgumentos? PARENTESIS_DER)?
    | PARENTESIS_IZQ listaArgumentos? PARENTESIS_DER
    ;

listaArgumentos
    : expresion (COMA expresion)*
    ;

expresion
    : PARENTESIS_IZQ expresion PARENTESIS_DER
    | crearObjeto
    | acceso
    | literal
    | (NEGACION | MENOS) expresion
    | expresion (MULTIPLICACION | DIVISION | MODULO) expresion
    | expresion (MAS | MENOS) expresion
    | expresion (MENOR_QUE | MAYOR_QUE | MENOR_IGUAL | MAYOR_IGUAL) expresion
    | expresion (IGUAL_IGUAL | DIFERENTE) expresion
    | expresion Y_LOGICO expresion
    | expresion O_LOGICO expresion
    ;

literal
    : ENTERO
    | DECIMAL
    | CADENA
    | CARACTER
    | VERUM
    | FALSUS
    | NULL
    ;