
package test;

import org.antlr.v4.runtime.*;
import generated.JavaLexer;
import generated.JavaParser;
import ast.base.ASTNode;
import ast.declarations.ProgramNode;
import visitor.JavaToASTVisitor;
import symboltable.SymbolTable;
import symboltable.SymbolTableBuilder;
import semantic.SemanticAnalyzer;

import java.io.FileInputStream;

public class SemanticAnalyzerTest {

    public static void main(String[] args) throws Exception {

        // Read Java test file
       // String filePath = "tests/java/valid/TestClass.java";
     //  String filePath = "tests/java/invalid/UndeclaredVariableTest.java";
       // String filePath = "tests/java/invalid/DuplicateVariableTest.java";

       //String filePath = "tests/java/invalid/TypeMismatchTest.java";
      String filePath = "tests/java/invalid/ReturnTypeTest.java";
        CharStream input = CharStreams.fromStream(
            new FileInputStream(filePath)
        );

        // Lexer
        JavaLexer lexer = new JavaLexer(input);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // Parser
        JavaParser parser = new JavaParser(tokens);

        JavaParser.CompilationUnitContext tree =
            parser.compilationUnit();

        // Parse Tree to AST
        JavaToASTVisitor visitor = new JavaToASTVisitor();

       ASTNode result = visitor.visitCompilationUnit(tree);

ProgramNode program = (ProgramNode) result;
        // Build Symbol Table
        SymbolTableBuilder builder = new SymbolTableBuilder();

        SymbolTable symbolTable = builder.build(program);

        // Semantic Analysis
        SemanticAnalyzer analyzer =
            new SemanticAnalyzer(symbolTable);

        analyzer.analyze(program);
    }
}
