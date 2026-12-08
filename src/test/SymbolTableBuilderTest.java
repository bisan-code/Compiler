
package test;

import org.antlr.v4.runtime.*;

import generated.JavaLexer;
import generated.JavaParser;

import visitor.JavaToASTVisitor;

import ast.declarations.ProgramNode;

import symboltable.Symbol;
import symboltable.SymbolTable;
import symboltable.SymbolTableBuilder;

public class SymbolTableBuilderTest {

    public static void main(String[] args) throws Exception {

        // 1. Read Java source file
        CharStream input = CharStreams.fromFileName(
            "tests/java/valid/TestClass.java"
        );

        // 2. Create Lexer
        JavaLexer lexer = new JavaLexer(input);

        // 3. Create Token Stream
        CommonTokenStream tokens =
            new CommonTokenStream(lexer);

        // 4. Create Parser
        JavaParser parser = new JavaParser(tokens);

        JavaParser.CompilationUnitContext tree =
            parser.compilationUnit();

        // 5. Build AST
        JavaToASTVisitor visitor =
            new JavaToASTVisitor();

        ProgramNode program =
            (ProgramNode) visitor.visit(tree);

        // 6. Build Symbol Table from AST
        SymbolTableBuilder builder =
            new SymbolTableBuilder();

        SymbolTable table = builder.build(program);

        // 7. Print Symbol Table
        System.out.println("=== Generated Symbol Table ===");

        for (Symbol symbol : table.querySymbols()) {

            System.out.println(
                "Name: " + symbol.getName() +
                " | Kind: " + symbol.getKind() +
                " | Type: " + symbol.getType() +
                " | Scope: " + symbol.getScope() +
                " | Line: " + symbol.getLineNumber() +
                " | Value: " + symbol.getValue()
            );
        }
    }
}
