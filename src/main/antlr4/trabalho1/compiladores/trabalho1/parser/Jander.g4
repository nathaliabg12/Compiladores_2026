lexer grammar Jander;

PALAVRA_CHAVE: 'algoritmo' | 'declare' | 'leia' | 'escreva' | 'fim_algoritmo' | 'se' | 'senao' 
| 'fim_se' | 'caso' | 'fim_caso' | 'para' | 'fim_para' | 'enquanto' | 'fim_enquanto' | 'faca' | 
'fim_registro' | 'ate' | 'funcao' | 'fim_funcao' | 'procedimento' | 'fim_procedimento' |  
'registro' | 'var' | 'constante' | 'tipo' | 'retorne' | 'entao' | 'seja';

TIPO: 'inteiro' | 'real' | 'literal' | 'lógico';

BOOLEANO: 'verdadeiro' | 'falso';

ARIT: '+' | '-' | '*' | '/' | '%';

RELAC:  '>' | '<' | '>=' | '<=' | '<>' | '=';

LOGICO:'e' | 'ou' | 'nao';

ATRIB:'<-';

PONTEIRO: '^';

ENDERECO: '&';

DELIM: ':';

VIRGULA: ',';

ABREPAR: '(';

FECHAPAR: ')';

ABRECOL: '[';

FECHACOL: ']';

INTERVALO: '..';

PONTO: '.';

CADEIA : '"' (~["\\\r\n] | ESC_SEQ)* '"' ;

fragment ESC_SEQ : '\\' . ; 

NUM_REAL : [0-9]+ '.' [0-9]+ ;
NUM_INT  : [0-9]+ ;
IDENT    : [a-zA-Z_] [a-zA-Z0-9_]* ;

COMENTARIO : '{' .*? '}' -> skip ;

WS : [ \t\r\n]+ -> skip ;



CADEIA_NAO_FECHADA : '"' (~["\r\n])* ;

COMENTARIO_NAO_FECHADO : '{' (~'}')* ;

INVALIDO : . ;