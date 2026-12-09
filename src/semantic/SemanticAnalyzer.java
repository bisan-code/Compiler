
package semantic;
import java.util.HashSet;
import java.util.Set;
import ast.statements.BlockNode;
import ast.statements.ReturnNode;
import ast.statements.ExpressionStatementNode;
import ast.statements.LocalVariableNode;
import ast.expressions.IdentifierNode;
import ast.expressions.MemberAccessNode;
import ast.expressions.MethodCallNode;
import ast.expressions.LiteralNode;
import ast.base.ASTNode;
import ast.declarations.ProgramNode;
import ast.declarations.ClassNode;
import ast.declarations.MethodNode;
import ast.declarations.ParameterNode;
import symboltable.SymbolTable;

public class SemanticAnalyzer {

    private SymbolTable symbolTable;

    public SemanticAnalyzer(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public void analyze(ProgramNode program) {

        System.out.println("=== Semantic Analysis ===");

        for (ASTNode node : program.getChildren()) {

            if (node instanceof ClassNode) {

                ClassNode classNode = (ClassNode) node;

                analyzeClass(classNode);
            }
        }
    }

    private void analyzeClass(ClassNode classNode) {

        for (ASTNode member : classNode.getMembers()) {

            if (member instanceof MethodNode) {

                MethodNode method = (MethodNode) member;

                analyzeMethod(method, classNode.getClassName());
            }
        }
    }

    private void analyzeMethod(
        MethodNode method,
        String className
    ) {

        System.out.println(
            "Analyzing method: " + method.getMethodName()
        );

        checkDuplicateVariables(method);

        
    checkBlock(
    method.getBody(),
    method.getMethodName(),
    className,
    method.getReturnType()
);

        
    }


private boolean isDeclared(
    String variableName,
    String methodName,
    String className
) {

    // البحث في نطاق الدالة (Parameters و Local Variables)
    if (symbolTable.searchSymbol(variableName, methodName) != null) {
        return true;
    }

    // البحث في نطاق الكلاس (Fields)
    if (symbolTable.searchSymbol(variableName, className) != null) {
        return true;
    }

    return false;
}


private void checkExpression(
    ASTNode expression,
    String methodName,
    String className
) {

    if (expression == null) {
        return;
    }

    // Identifier
    if (expression instanceof IdentifierNode) {

        IdentifierNode identifier = (IdentifierNode) expression;
        String name = identifier.getName();

        if (!isDeclared(name, methodName, className)) {

            System.out.println(
                "Semantic Error: Variable '" + name
                + "' is not declared at line "
                + identifier.getLineNumber()
            );
        }
    }

    // Member Access
    else if (expression instanceof MemberAccessNode) {

    MemberAccessNode member = (MemberAccessNode) expression;

    // System.out is a built-in Java reference
    if (member.getTarget() instanceof IdentifierNode) {

        IdentifierNode target =
            (IdentifierNode) member.getTarget();

        if (target.getName().equals("System")) {
            return;
        }
    }

    checkExpression(
        member.getTarget(),
        methodName,
        className
    );
}

    // Method Call
    else if (expression instanceof MethodCallNode) {

        MethodCallNode call = (MethodCallNode) expression;

        checkExpression(
            call.getTarget(),
            methodName,
            className
        );

        for (ASTNode argument : call.getArguments()) {

            checkExpression(
                argument,
                methodName,
                className
            );
        }
    }

    // Literal: لا يحتاج إلى فحص
    else if (expression instanceof LiteralNode) {
        return;
        
    }

    
}


private void checkBlock(
    BlockNode block,
    String methodName,
    String className,
     String methodReturnType
) {

    if (block == null) {
        return;
    }

    for (ASTNode statement : block.getStatements()) {

        // Return Statement
        if (statement instanceof ReturnNode) {

    ReturnNode returnNode = (ReturnNode) statement;

    checkExpression(
        returnNode.getValue(),
        methodName,
        className
    );

    checkReturnType(returnNode, methodReturnType);
}

        // Expression Statement
        else if (statement instanceof ExpressionStatementNode) {

            ExpressionStatementNode expressionStatement =
                (ExpressionStatementNode) statement;

            checkExpression(
                expressionStatement.getExpression(),
                methodName,
                className
            );
        }

        // Local Variable Declaration
        else if (statement instanceof LocalVariableNode) {

    LocalVariableNode localVariable =
        (LocalVariableNode) statement;

    checkExpression(
        localVariable.getInitialValue(),
        methodName,
        className
    );

    checkLocalVariableType(localVariable);

        }
    }
}




private void checkDuplicateVariables(MethodNode method) {

    Set<String> declaredNames = new HashSet<>();

    // Check method parameters
    for (ParameterNode parameter : method.getParameters()) {

        String name = parameter.getName();

        if (!declaredNames.add(name)) {

            System.out.println(
                "Semantic Error: Duplicate variable '"
                + name + "' at line "
                + parameter.getLineNumber()
            );
        }
    }

    // Check local variables
    if (method.getBody() != null) {

        for (ASTNode statement : method.getBody().getStatements()) {

            if (statement instanceof LocalVariableNode) {

                LocalVariableNode local =
                    (LocalVariableNode) statement;

                String name = local.getName();

                if (!declaredNames.add(name)) {

                    System.out.println(
                        "Semantic Error: Duplicate variable '"
                        + name + "' at line "
                        + local.getLineNumber()
                    );
                }
            }
        }
    }
}

        private void checkLocalVariableType(LocalVariableNode variable) {

            ASTNode initialValue = variable.getInitialValue();

            // No initial value means nothing to check
            if (initialValue == null) {
                return;
            }

            // We currently check literal values only
            if (initialValue instanceof LiteralNode) {

                LiteralNode literal = (LiteralNode) initialValue;

                String variableType = variable.getType();
                String valueType = literal.getLiteralType();

                boolean compatible = false;

                if (variableType.equals("int")
                        && valueType.equals("INTEGER")) {

                    compatible = true;
                }

                else if (variableType.equals("String")
                        && valueType.equals("STRING")) {

                    compatible = true;
                }

                if (!compatible) {

                    System.out.println(
                        "Semantic Error: Type mismatch for variable '"
                        + variable.getName()
                        + "'. Expected " + variableType
                        + " but found " + valueType
                        + " at line " + variable.getLineNumber()
                    );
                }
            }
        }



        private void checkReturnType(
    ReturnNode returnNode,
    String expectedType
) {

    ASTNode value = returnNode.getValue();

    // Void method should not return a value
    if (expectedType.equals("void")) {

        if (value != null) {
            System.out.println(
                "Semantic Error: Void method should not return a value at line "
                + returnNode.getLineNumber()
            );
        }

        return;
    }

    // Non-void method should return a value
    if (value == null) {

        System.out.println(
            "Semantic Error: Method should return "
            + expectedType
            + " but no value was returned at line "
            + returnNode.getLineNumber()
        );

        return;
    }

    // Currently, check literal return values only
    if (value instanceof LiteralNode) {

        LiteralNode literal = (LiteralNode) value;

        String actualType = literal.getLiteralType();

        boolean compatible = false;

        if (expectedType.equals("int")
                && actualType.equals("INTEGER")) {

            compatible = true;
        }

        else if (expectedType.equals("String")
                && actualType.equals("STRING")) {

            compatible = true;
        }

        if (!compatible) {

            System.out.println(
                "Semantic Error: Return type mismatch. Expected "
                + expectedType
                + " but found "
                + actualType
                + " at line "
                + returnNode.getLineNumber()
            );
        }
    }
}


    
}
