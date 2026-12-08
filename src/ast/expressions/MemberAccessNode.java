
package ast.expressions;

import ast.base.ASTNode;

public class MemberAccessNode extends ASTNode {

    private ASTNode target;
    private String memberName;

    public MemberAccessNode(
        ASTNode target,
        String memberName,
        int lineNumber
    ) {
        super("MemberAccess", lineNumber);

        this.target = target;
        this.memberName = memberName;
    }

    public ASTNode getTarget() {
        return target;
    }

    public String getMemberName() {
        return memberName;
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + memberName
        );

        if (target != null) {
            target.print(indentation + "  ");
        }
    }
}
