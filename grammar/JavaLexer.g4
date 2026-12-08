
lexer grammar JavaLexer;

@header {
package generated;
}


// =====================================
PACKAGE   : 'package';
IMPORT    : 'import';
PUBLIC    : 'public';
PRIVATE   : 'private';
PROTECTED : 'protected';
STATIC    : 'static';
FINAL     : 'final';
CLASS     : 'class';
VOID      : 'void';
INT       : 'int';
STRING_KW : 'String';
RETURN    : 'return';
NEW       : 'new';
IF        : 'if';
ELSE      : 'else';
WHILE     : 'while';
FOR       : 'for';
TRUE      : 'true';
FALSE     : 'false';
NULL      : 'null';


// =====================================

EQUAL          : '==';
NOT_EQUAL      : '!=';
LESS_EQUAL     : '<=';
GREATER_EQUAL  : '>=';
AND            : '&&';
OR             : '||';

ASSIGN         : '=';
PLUS           : '+';
MINUS          : '-';
MULTIPLY       : '*';
DIVIDE         : '/';
MODULO         : '%';
LESS           : '<';
GREATER        : '>';
NOT            : '!';


// =====================================

LPAREN    : '(';
RPAREN    : ')';
LBRACE    : '{';
RBRACE    : '}';
LBRACK    : '[';
RBRACK    : ']';
SEMICOLON : ';';
COMMA     : ',';
DOT       : '.';
COLON     : ':';


// =====================================

STRING_LITERAL
    : '"' (ESCAPE_SEQUENCE | ~["\\\r\n])* '"'
    ;


// =====================================

CHAR_LITERAL
    : '\'' (ESCAPE_SEQUENCE | ~['\\\r\n]) '\''
    ;


// =====================================

FLOAT_LITERAL
    : DIGIT+ '.' DIGIT+
    ;

INTEGER_LITERAL
    : DIGIT+
    ;


// =====================================

IDENTIFIER
    : LETTER (LETTER | DIGIT)*
    ;


// =====================================

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;


// =====================================

WS
    : [ \t\r\n]+ -> skip
    ;


// =====================================

fragment LETTER
    : [a-zA-Z_]
    ;

fragment DIGIT
    : [0-9]
    ;

fragment ESCAPE_SEQUENCE
    : '\\' [btnfr"'\\]
    ;
