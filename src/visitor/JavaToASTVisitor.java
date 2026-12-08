
package visitor;
import ast.statements.LocalVariableNode;
import ast.declarations.ParameterNode;
import ast.statements.ReturnNode;
import ast.expressions.IdentifierNode;
import ast.expressions.LiteralNode;
import ast.expressions.MemberAccessNode;
import ast.expressions.MethodCallNode;
import ast.declarations.MethodNode;
import ast.statements.BlockNode;
import ast.declarations.FieldNode;


import generated.JavaParser;
import generated.JavaParserBaseVisitor;

import ast.base.ASTNode;
import ast.declarations.ProgramNode;
import ast.declarations.PackageNode;
import ast.declarations.ClassNode;

public class JavaToASTVisitor
        extends JavaParserBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitCompilationUnit(
            JavaParser.CompilationUnitContext ctx) {

        ProgramNode program =
            new ProgramNode(ctx.getStart().getLine());

        if (ctx.packageDeclaration() != null) {
            program.addChild(
                visit(ctx.packageDeclaration())
            );
        }

        program.addChild(
            visit(ctx.classDeclaration())
        );

        return program;
    }

    @Override
    public ASTNode visitPackageDeclaration(
            JavaParser.PackageDeclarationContext ctx) {

        String packageName =
            ctx.qualifiedName().getText();

        return new PackageNode(
            packageName,
            ctx.getStart().getLine()
        );
    }

   
@Override
public ASTNode visitClassDeclaration(
        JavaParser.ClassDeclarationContext ctx) {

    String className = ctx.IDENTIFIER().getText();

    ClassNode classNode = new ClassNode(
        className,
        ctx.getStart().getLine()
    );

    for (JavaParser.ClassMemberContext member : ctx.classMember()) {
        ASTNode memberNode = visit(member);

        if (memberNode != null) {
            classNode.addMember(memberNode);
        }
    }

    return classNode;
}


@Override
public ASTNode visitFieldDeclaration(
        JavaParser.FieldDeclarationContext ctx) {

    String type = ctx.type().getText();

    String fieldName = ctx.IDENTIFIER().getText();

    ASTNode initialValue = null;

    if (ctx.expression() != null) {
        initialValue = visit(ctx.expression());
    }

    return new FieldNode(
        type,
        fieldName,
        initialValue,
        ctx.getStart().getLine()
    );
}

@Override
public ASTNode visitExpression(
        JavaParser.ExpressionContext ctx) {

    ASTNode current = visit(ctx.primaryExpression());

    for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {

        String memberName = ctx.IDENTIFIER(i).getText();

        boolean isMethodCall =
            ctx.LPAREN() != null
            && i == ctx.IDENTIFIER().size() - 1;

        if (isMethodCall) {

            MethodCallNode methodCall = new MethodCallNode(
                current,
                memberName,
                ctx.getStart().getLine()
            );

            if (ctx.argumentList() != null) {
                for (JavaParser.ExpressionContext argument
                        : ctx.argumentList().expression()) {

                    methodCall.addArgument(visit(argument));
                }
            }

            current = methodCall;

        } else {

            current = new MemberAccessNode(
                current,
                memberName,
                ctx.getStart().getLine()
            );
        }
    }

    return current;
}


@Override
public ASTNode visitPrimaryExpression(
        JavaParser.PrimaryExpressionContext ctx) {

    if (ctx.INTEGER_LITERAL() != null) {
        return new LiteralNode(
            ctx.getText(),
            "INTEGER",
            ctx.getStart().getLine()
        );
    }

    if (ctx.STRING_LITERAL() != null) {
        return new LiteralNode(
            ctx.getText(),
            "STRING",
            ctx.getStart().getLine()
        );
    }

    if (ctx.IDENTIFIER() != null) {
        return new IdentifierNode(
            ctx.getText(),
            ctx.getStart().getLine()
        );
    }

    return null;
}





@Override
public ASTNode visitMethodDeclaration(
        JavaParser.MethodDeclarationContext ctx) {

    String returnType = ctx.returnType().getText();
    String methodName = ctx.IDENTIFIER().getText();

    BlockNode body = (BlockNode) visit(ctx.block());

    MethodNode method = new MethodNode(
        returnType,
        methodName,
        body,
        ctx.getStart().getLine()
    );

    // Read method parameters
    if (ctx.parameterList() != null) {

        for (JavaParser.ParameterContext parameterCtx
                : ctx.parameterList().parameter()) {

            String parameterType = parameterCtx.type().getText();
            String parameterName = parameterCtx.IDENTIFIER().getText();

            ParameterNode parameter = new ParameterNode(
                parameterType,
                parameterName,
                parameterCtx.getStart().getLine()
            );

            method.addParameter(parameter);
        }
    }

    return method;
}



@Override
public ASTNode visitBlock(
        JavaParser.BlockContext ctx) {

    BlockNode block = new BlockNode(
        ctx.getStart().getLine()
    );

    for (JavaParser.StatementContext statement : ctx.statement()) {
        ASTNode statementNode = visit(statement);

        if (statementNode != null) {
            block.addStatement(statementNode);
        }
    }

    return block;
}



@Override
public ASTNode visitStatement(
        JavaParser.StatementContext ctx) {

    // Local Variable Declaration
    if (ctx.localVariableDeclaration() != null) {
        return visit(ctx.localVariableDeclaration());
    }

    // Return Statement
    if (ctx.RETURN() != null) {
        ASTNode expression = null;

        if (ctx.expression() != null) {
            expression = visit(ctx.expression());
        }

        return new ReturnNode(
            expression,
            ctx.getStart().getLine()
        );
    }

    // Expression Statement
    if (ctx.expression() != null) {
        ASTNode expression = visit(ctx.expression());

        return new ast.statements.ExpressionStatementNode(
            expression,
            ctx.getStart().getLine()
        );
    }

    return null;
}


@Override
public ASTNode visitLocalVariableDeclaration(
    JavaParser.LocalVariableDeclarationContext ctx
) {

    String type = ctx.type().getText();
    String name = ctx.IDENTIFIER().getText();

    ASTNode initialValue = null;

    if (ctx.expression() != null) {
        initialValue = visit(ctx.expression());
    }

    return new LocalVariableNode(
        type,
        name,
        initialValue,
        ctx.getStart().getLine()
    );
}


}
