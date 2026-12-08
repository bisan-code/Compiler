
package ast.statements;

import ast.base.ASTNode;

public class ReturnNode extends ASTNode {

    private ASTNode value;

    public ReturnNode(ASTNode value, int lineNumber) {
        super("Return", lineNumber);
        this.value = value;
    }

    public ASTNode getValue() {
        return value;
    }

    @Override
    public void print(String indentation) {

        System.out.println(indentation + nodeName);

        if (value != null) {
            value.print(indentation + "  ");
        }
    }
}
