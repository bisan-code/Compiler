
package ast.declarations;

import ast.base.ASTNode;

public class FieldNode extends ASTNode {

    private String type;
    private String fieldName;
    private ASTNode initialValue;

    public FieldNode(
        String type,
        String fieldName,
        ASTNode initialValue,
        int lineNumber
    ) {
        super("Field", lineNumber);

        this.type = type;
        this.fieldName = fieldName;
        this.initialValue = initialValue;
    }

    public String getType() {
        return type;
    }

    public String getFieldName() {
        return fieldName;
    }

    public ASTNode getInitialValue() {
        return initialValue;
    }

    @Override
    public void print(String indentation) {

        System.out.println(
            indentation + nodeName + ": "
            + type + " " + fieldName
        );

        if (initialValue != null) {
            System.out.println(indentation + "  Initial Value:");

            initialValue.print(indentation + "    ");
        }
    }
}
