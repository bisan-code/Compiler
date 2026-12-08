
package test;

import org.antlr.v4.runtime.*;
import generated.JavaLexer;
import generated.JavaParser;
import visitor.JavaToASTVisitor;
import ast.base.ASTNode;

public class VisitorTest {

    public static void main(String[] args) throws Exception {

        CharStream input = CharStreams.fromFileName(
            "tests/java/valid/TestClass.java"
        );

        JavaLexer lexer = new JavaLexer(input);

        CommonTokenStream tokens =
            new CommonTokenStream(lexer);

        JavaParser parser = new JavaParser(tokens);

        JavaParser.CompilationUnitContext tree =
            parser.compilationUnit();

        JavaToASTVisitor visitor =
            new JavaToASTVisitor();

        ASTNode ast = visitor.visit(tree);

        ast.print("");
    }
}
