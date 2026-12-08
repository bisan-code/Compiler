
package ast.expressions;

import ast.base.ASTNode;

public class IdentifierNode extends ASTNode {

    private String name;

    public IdentifierNode(String name, int lineNumber) {
        super("Identifier", lineNumber);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + name
        );
    }
}
