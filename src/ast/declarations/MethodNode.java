
package ast.declarations;

import ast.base.ASTNode;
import ast.statements.BlockNode;

public class MethodNode extends ASTNode {

    private String returnType;
    private String methodName;
    private BlockNode body;

    public MethodNode(
        String returnType,
        String methodName,
        BlockNode body,
        int lineNumber
    ) {
        super("Method", lineNumber);

        this.returnType = returnType;
        this.methodName = methodName;
        this.body = body;
    }

    public String getReturnType() {
        return returnType;
    }

    public String getMethodName() {
        return methodName;
    }

    public BlockNode getBody() {
        return body;
    }

    @Override
    public void print(String indentation) {

        System.out.println(
            indentation + nodeName + ": "
            + returnType + " " + methodName
        );

        if (body != null) {
            body.print(indentation + "  ");
        }
    }
}
