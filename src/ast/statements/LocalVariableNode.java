
package ast.statements;

import ast.base.ASTNode;

public class LocalVariableNode extends ASTNode {

    private String type;
    private String name;
    private ASTNode initialValue;

    public LocalVariableNode(
        String type,
        String name,
        ASTNode initialValue,
        int lineNumber
    ) {
        super("LocalVariable", lineNumber);

        this.type = type;
        this.name = name;
        this.initialValue = initialValue;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public ASTNode getInitialValue() {
        return initialValue;
    }

    @Override
    public void print(String indentation) {

        System.out.println(
            indentation + nodeName + ": " + type + " " + name
        );

        if (initialValue != null) {
            System.out.println(indentation + "  Initial Value:");
            initialValue.print(indentation + "    ");
        }
    }
}
