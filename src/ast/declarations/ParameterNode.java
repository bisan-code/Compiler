
package ast.declarations;

import ast.base.ASTNode;

public class ParameterNode extends ASTNode {

    private String type;
    private String name;

    public ParameterNode(String type, String name, int lineNumber) {
        super("Parameter", lineNumber);

        this.type = type;
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + type + " " + name
        );
    }
}
