
package ast.declarations;

import ast.base.ASTNode;
import java.util.ArrayList;
import java.util.List;

public class ClassNode extends ASTNode {

    private String className;
    private List<ASTNode> members;

    public ClassNode(String className, int lineNumber) {
        super("Class", lineNumber);
        this.className = className;
        this.members = new ArrayList<>();
    }

    public String getClassName() {
        return className;
    }

    public List<ASTNode> getMembers() {
        return members;
    }

    public void addMember(ASTNode member) {
        members.add(member);
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + className
        );

        for (ASTNode member : members) {
            member.print(indentation + "  ");
        }
    }
}
