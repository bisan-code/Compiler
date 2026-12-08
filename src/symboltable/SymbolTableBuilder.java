
package symboltable;
import ast.statements.BlockNode;
import ast.statements.LocalVariableNode;
import ast.base.ASTNode;
import ast.declarations.ProgramNode;
import ast.declarations.ClassNode;
import ast.declarations.FieldNode;
import ast.declarations.MethodNode;
import ast.declarations.ParameterNode;
import ast.expressions.LiteralNode;

public class SymbolTableBuilder {

    private SymbolTable symbolTable;

    public SymbolTableBuilder() {
        symbolTable = new SymbolTable();
    }

    // Build the Symbol Table from AST
    public SymbolTable build(ProgramNode program) {

        for (ASTNode node : program.getChildren()) {

            if (node instanceof ClassNode) {
                processClass((ClassNode) node);
            }
        }

        return symbolTable;
    }

    // Process Class
    private void processClass(ClassNode classNode) {

        String className = classNode.getClassName();

        Symbol classSymbol = new Symbol(
            className,
            "Class",
            null,
            "Global",
            classNode.getLineNumber(),
            null
        );

        symbolTable.addSymbol(classSymbol);

        for (ASTNode member : classNode.getMembers()) {

            if (member instanceof FieldNode) {
                processField((FieldNode) member, className);
            }

            else if (member instanceof MethodNode) {
                processMethod((MethodNode) member, className);
            }
        }
    }

    // Process Field
    private void processField(FieldNode field, String className) {

        Object value = null;

        if (field.getInitialValue() instanceof LiteralNode) {
            LiteralNode literal =
                (LiteralNode) field.getInitialValue();

            value = literal.getValue();
        }

        Symbol fieldSymbol = new Symbol(
            field.getFieldName(),
            "Field",
            field.getType(),
            className,
            field.getLineNumber(),
            value
        );

        symbolTable.addSymbol(fieldSymbol);
    }

    // Process Method
    private void processMethod(MethodNode method, String className) {

        Symbol methodSymbol = new Symbol(
            method.getMethodName(),
            "Method",
            method.getReturnType(),
            className,
            method.getLineNumber(),
            null
        );

        symbolTable.addSymbol(methodSymbol);

        for (ParameterNode parameter : method.getParameters()) {

            Symbol parameterSymbol = new Symbol(
                parameter.getName(),
                "Parameter",
                parameter.getType(),
                method.getMethodName(),
                parameter.getLineNumber(),
                null
            );

            symbolTable.addSymbol(parameterSymbol);
        }
        // Process local variables
        processLocalVariables(method.getBody(), method.getMethodName());
        
    }


    public SymbolTable getSymbolTable() {
        return symbolTable;
    }


    // Process Local Variables
private void processLocalVariables(BlockNode block, String methodName) {

    for (ASTNode statement : block.getStatements()) {

        if (statement instanceof LocalVariableNode) {

            LocalVariableNode localVariable =
                (LocalVariableNode) statement;

            Object value = null;

            if (localVariable.getInitialValue() instanceof LiteralNode) {
                LiteralNode literal =
                    (LiteralNode) localVariable.getInitialValue();

                value = literal.getValue();
            }

            Symbol localSymbol = new Symbol(
                localVariable.getName(),
                "LocalVariable",
                localVariable.getType(),
                methodName,
                localVariable.getLineNumber(),
                value
            );

            symbolTable.addSymbol(localSymbol);
        }
    }
}
}
