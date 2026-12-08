
package ast.expressions;

import ast.base.ASTNode;

public class LiteralNode extends ASTNode {

    private String value;
    private String literalType;

    public LiteralNode(
        String value,
        String literalType,
        int lineNumber
    ) {
        super("Literal", lineNumber);

        this.value = value;
        this.literalType = literalType;
    }

    public String getValue() {
        return value;
    }

    public String getLiteralType() {
        return literalType;
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": "
            + literalType + " = " + value
        );
    }
}
