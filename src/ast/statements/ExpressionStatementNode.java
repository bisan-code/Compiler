
package ast.statements;

import ast.base.ASTNode;

public class ExpressionStatementNode extends ASTNode {

    private ASTNode expression;

    public ExpressionStatementNode(
        ASTNode expression,
        int lineNumber
    ) {
        super("ExpressionStatement", lineNumber);
        this.expression = expression;
    }

    public ASTNode getExpression() {
        return expression;
    }

    @Override
    public void print(String indentation) {
        System.out.println(indentation + nodeName);

        if (expression != null) {
            expression.print(indentation + "  ");
        }
    }
}
