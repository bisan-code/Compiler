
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
      returnType IDENTIFIER
      LPAREN parameterList? RPAREN
      block
    ;

    returnType
    : type
    | VOID
    ;

    parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : type IDENTIFIER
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
    : localVariableDeclaration
    | RETURN expression? SEMICOLON
    | expression SEMICOLON
    ;



localVariableDeclaration
    : type IDENTIFIER (ASSIGN expression)? SEMICOLON
    ;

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
