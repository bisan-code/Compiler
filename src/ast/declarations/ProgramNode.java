
package ast.declarations;

import ast.base.ASTNode;
import java.util.ArrayList;
import java.util.List;

public class ProgramNode extends ASTNode {

    private List<ASTNode> children;

    public ProgramNode(int lineNumber) {
        super("Program", lineNumber);
        this.children = new ArrayList<>();
    }

    public List<ASTNode> getChildren() {
        return children;
    }

    public void addChild(ASTNode child) {
        children.add(child);
    }

    @Override
    public void print(String indentation) {

        System.out.println(indentation + nodeName);

        for (ASTNode child : children) {
            child.print(indentation + "  ");
        }
    }
}
