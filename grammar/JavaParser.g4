
parser grammar JavaParser;

@header {
package generated;
}

options {
    tokenVocab = JavaLexer;
}

// =====================================

compilationUnit
    : packageDeclaration? classDeclaration EOF
    ;

// =====================================

packageDeclaration
    : PACKAGE qualifiedName SEMICOLON
    ;

qualifiedName
    : IDENTIFIER (DOT IDENTIFIER)*
    ;

// =====================================

classDeclaration
    : PUBLIC? CLASS IDENTIFIER LBRACE classMember* RBRACE
    ;

// =====================================

classMember
    : fieldDeclaration
    | methodDeclaration
    ;


// =====================================

fieldDeclaration
    : (PRIVATE | PUBLIC | PROTECTED)?
      type IDENTIFIER
      (ASSIGN expression)?
      SEMICOLON
    ;


// =====================================

methodDeclaration
    : (PUBLIC | PRIVATE | PROTECTED)?
      VOID IDENTIFIER
      LPAREN RPAREN
      block
    ;


// =====================================

type
    : INT
    | STRING_KW
    ;


// =====================================

block
    : LBRACE statement* RBRACE
    ;


// =====================================

statement
    : RETURN expression? SEMICOLON
    | expression SEMICOLON
    ;


// =====================================

expression
    : primaryExpression (DOT IDENTIFIER)*
      (LPAREN argumentList? RPAREN)?
    ;

primaryExpression
    : IDENTIFIER
    | INTEGER_LITERAL
    | STRING_LITERAL
    ;

argumentList
    : expression (COMMA expression)*
    ;
