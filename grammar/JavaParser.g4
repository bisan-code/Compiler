
parser grammar JavaParser;

options {
    tokenVocab = JavaLexer;
}

// =====================================
// Entry Point
// =====================================

compilationUnit
    : packageDeclaration? classDeclaration EOF
    ;

// =====================================
// Package
// =====================================

packageDeclaration
    : PACKAGE qualifiedName SEMICOLON
    ;

qualifiedName
    : IDENTIFIER (DOT IDENTIFIER)*
    ;

// =====================================
// Class
// =====================================

classDeclaration
    : PUBLIC? CLASS IDENTIFIER LBRACE classMember* RBRACE
    ;

// =====================================
// Class Members
// =====================================

classMember
    : fieldDeclaration
    | methodDeclaration
    ;

// =====================================
// Fields
// =====================================

fieldDeclaration
    : (PRIVATE | PUBLIC | PROTECTED)?
      type IDENTIFIER
      (ASSIGN expression)?
      SEMICOLON
    ;

// =====================================
// Methods
// =====================================

methodDeclaration
    : (PUBLIC | PRIVATE | PROTECTED)?
      VOID IDENTIFIER
      LPAREN RPAREN
      block
    ;

// =====================================
// Types
// =====================================

type
    : INT
    | STRING_KW
    ;

// =====================================
// Blocks
// =====================================

block
    : LBRACE statement* RBRACE
    ;

// =====================================
// Statements
// =====================================

statement
    : RETURN expression? SEMICOLON
    | expression SEMICOLON
    ;

// =====================================
// Expressions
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
