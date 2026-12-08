
package ast.statements;

import ast.base.ASTNode;
import java.util.ArrayList;
import java.util.List;

public class BlockNode extends ASTNode {

    private List<ASTNode> statements;

    public BlockNode(int lineNumber) {
        super("Block", lineNumber);
        this.statements = new ArrayList<>();
    }

    public List<ASTNode> getStatements() {
        return statements;
    }

    public void addStatement(ASTNode statement) {
        statements.add(statement);
    }

    @Override
    public void print(String indentation) {
        System.out.println(indentation + nodeName);

        for (ASTNode statement : statements) {
            statement.print(indentation + "  ");
        }
    }
}
