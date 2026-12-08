
package test;

import ast.declarations.*;
import ast.statements.*;
import ast.expressions.*;

public class ASTTest {

    public static void main(String[] args) {

        // Create Program
        ProgramNode program = new ProgramNode(1);

        // Create Package
        PackageNode packageNode =
            new PackageNode("tests.java.valid", 1);

        program.addChild(packageNode);

        // Create Class
        ClassNode classNode =
            new ClassNode("TestClass", 3);

        program.addChild(classNode);

        // Create Field
        FieldNode age = new FieldNode(
            "int",
            "age",
            new LiteralNode("25", "INTEGER", 4),
            4
        );

        classNode.addMember(age);

        // Create Method Body
        BlockNode body = new BlockNode(6);

        // Create System.out.println("Hello")
        IdentifierNode system =
            new IdentifierNode("System", 7);

        MemberAccessNode systemOut =
            new MemberAccessNode(system, "out", 7);

        MethodCallNode println =
            new MethodCallNode(systemOut, "println", 7);

        println.addArgument(
            new LiteralNode("\"Hello\"", "STRING", 7)
        );

        ExpressionStatementNode statement =
            new ExpressionStatementNode(println, 7);

        body.addStatement(statement);

        // Create Method
        MethodNode method = new MethodNode(
            "void",
            "display",
            body,
            6
        );

        classNode.addMember(method);

        // Print AST
        program.print("");
    }
}
