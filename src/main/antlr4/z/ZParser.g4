parser grammar ZParser;

options {
    tokenVocab = ZLexer;
}

// --- Raiz del archivo y declaracion de clase ---
programaZ
    : paqueteZ? importacionZ* claseZ EOF
    ;

paqueteZ
    : PACKAGE rutaZ PUNTO_Y_COMA
    ;

importacionZ
    : IMPORT rutaZ (PUNTO MULTIPLICACION)? PUNTO_Y_COMA
    ;

rutaZ
    : IDENTIFICADOR (PUNTO IDENTIFICADOR)*
    ;

claseZ
    : PUBLICO? CLASE IDENTIFICADOR (EXTIENDE IDENTIFICADOR)?
      LLAVE_IZQUIERDA miembroZ* LLAVE_DERECHA
    ;

// --- Constructores, metodos y campos de clase ---
miembroZ
    : constructorZ
    | metodoZ
    | atributoZ
    ;

visibilidadZ
    : PUBLICO
    | PRIVADO
    | PROTEGIDO
    ;

constructorZ
    : visibilidadZ? IDENTIFICADOR
      PARENTESIS_IZQUIERDA listaParametros? PARENTESIS_DERECHA
      bloqueZ
    ;

metodoZ
    : SOBREESCRIBIR? visibilidadZ? tipoRetornoZ IDENTIFICADOR
      PARENTESIS_IZQUIERDA listaParametros? PARENTESIS_DERECHA
      bloqueZ
    ;

atributoZ
    : visibilidadZ? tipoZ corcheteVacio* IDENTIFICADOR (CORCHETE_IZQUIERDO expresionZ? CORCHETE_DERECHO)*
      (ASIGNACION valorZ)? PUNTO_Y_COMA
    ;

tipoRetornoZ
    : VACIO
    | tipoZ
    ;

listaParametros
    : parametroZ (COMA parametroZ)*
    ;

parametroZ
    : tipoZ corcheteVacio* IDENTIFICADOR
    ;

corcheteVacio
    : CORCHETE_IZQUIERDO CORCHETE_DERECHO
    ;

// --- Tipos soportados y valores iniciales ---
tipoZ
    : ENTERO_TIPO
    | DECIMAL_TIPO
    | CADENA_TIPO
    | CARACTER_TIPO
    | BOOLEANO_TIPO
    | IDENTIFICADOR
    ;

valorZ
    : expresionZ
    | listaValoresZ
    ;

listaValoresZ
    : LLAVE_IZQUIERDA (valorZ (COMA valorZ)*)? LLAVE_DERECHA
    ;

// --- Instrucciones, condiciones y ciclos ---
bloqueZ
    : LLAVE_IZQUIERDA sentenciaZ* LLAVE_DERECHA
    ;

cuerpoZ
    : bloqueZ
    | sentenciaZ
    ;

sentenciaZ
    : bloqueZ
    | variableLocalZ
    | condicionalIfZ
    | condicionalSwitchZ
    | cicloForZ
    | cicloWhileZ
    | cicloDoWhileZ
    | RETORNAR expresionZ? PUNTO_Y_COMA
    | ROMPER PUNTO_Y_COMA
    | CONTINUAR PUNTO_Y_COMA
    | llamadaSistemaZ PUNTO_Y_COMA
    | expresionZ PUNTO_Y_COMA
    ;

variableLocalZ
    : tipoZ corcheteVacio* IDENTIFICADOR (CORCHETE_IZQUIERDO expresionZ? CORCHETE_DERECHO)*
      (ASIGNACION valorZ)? PUNTO_Y_COMA
    ;

condicionalIfZ
    : SI PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA cuerpoZ
      (SINO SI PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA cuerpoZ)*
      (SINO cuerpoZ)?
    ;

condicionalSwitchZ
    : SEGUN PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA
      LLAVE_IZQUIERDA casoSwitchZ* defectoSwitchZ? LLAVE_DERECHA
    ;

casoSwitchZ
    : CASO expresionZ DOS_PUNTOS sentenciaZ*
    ;

defectoSwitchZ
    : DEFECTO DOS_PUNTOS sentenciaZ*
    ;

cicloForZ
    : PARA PARENTESIS_IZQUIERDA
      inicioForZ? PUNTO_Y_COMA
      expresionZ? PUNTO_Y_COMA
      pasoForZ?
      PARENTESIS_DERECHA cuerpoZ
    ;

inicioForZ
    : tipoZ IDENTIFICADOR ASIGNACION expresionZ
    | listaExprZ
    ;

pasoForZ
    : listaExprZ
    ;

cicloWhileZ
    : MIENTRAS PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA cuerpoZ
    ;

cicloDoWhileZ
    : HACER cuerpoZ MIENTRAS PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA PUNTO_Y_COMA
    ;

llamadaSistemaZ
    : IMPRIMIR_LINEA PARENTESIS_IZQUIERDA expresionZ? PARENTESIS_DERECHA
    | IMPRIMIR PARENTESIS_IZQUIERDA expresionZ? PARENTESIS_DERECHA
    | LEER_LINEA PARENTESIS_IZQUIERDA PARENTESIS_DERECHA
    ;

// --- Referencias, instancias y expresiones ---
accesoZ
    : (IDENTIFICADOR | ESTE_OBJETO) sufijoElemento*
    ;

sufijoElemento
    : PUNTO IDENTIFICADOR (PARENTESIS_IZQUIERDA listaExprZ? PARENTESIS_DERECHA)?
    | CORCHETE_IZQUIERDO expresionZ CORCHETE_DERECHO
    | PARENTESIS_IZQUIERDA listaExprZ? PARENTESIS_DERECHA
    ;

nuevoElementoZ
    : NUEVO tipoZ (CORCHETE_IZQUIERDO expresionZ CORCHETE_DERECHO)+ corcheteVacio*
    | NUEVO IDENTIFICADOR PARENTESIS_IZQUIERDA listaExprZ? PARENTESIS_DERECHA
    ;

listaExprZ
    : expresionZ (COMA expresionZ)*
    ;

expresionZ
    : PARENTESIS_IZQUIERDA expresionZ PARENTESIS_DERECHA
    | nuevoElementoZ
    | llamadaSistemaZ
    | accesoZ
    | literalElementoZ
    | (NEGACION | MENOS | INCREMENTO | DECREMENTO) expresionZ
    | expresionZ (INCREMENTO | DECREMENTO)
    | expresionZ (MULTIPLICACION | DIVISION | MODULO) expresionZ
    | expresionZ (MAS | MENOS) expresionZ
    | expresionZ (MENOR_QUE | MAYOR_QUE | MENOR_O_IGUAL | MAYOR_O_IGUAL) expresionZ
    | expresionZ (IGUAL_IGUAL | DIFERENTE) expresionZ
    | expresionZ Y_LOGICO expresionZ
    | expresionZ O_LOGICO expresionZ
    | <assoc=right> expresionZ INTERROGACION expresionZ DOS_PUNTOS expresionZ
    | <assoc=right> expresionZ (ASIGNACION | MAS_IGUAL | MENOS_IGUAL | POR_IGUAL) expresionZ
    ;

literalElementoZ
    : ENTERO_LITERAL
    | DECIMAL_LITERAL
    | CADENA_LITERAL
    | CARACTER_LITERAL
    | VERDADERO
    | FALSO
    | NULO
    ;