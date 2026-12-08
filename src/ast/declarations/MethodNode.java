
package ast.declarations;

import ast.base.ASTNode;
import ast.statements.BlockNode;

import java.util.ArrayList;
import java.util.List;

public class MethodNode extends ASTNode {

    private String returnType;
    private String methodName;
    private BlockNode body;
    private List<ParameterNode> parameters;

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
        this.parameters = new ArrayList<>();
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

    public List<ParameterNode> getParameters() {
        return parameters;
    }

    public void addParameter(ParameterNode parameter) {
        parameters.add(parameter);
    }

    @Override
    public void print(String indentation) {

        System.out.println(
            indentation + nodeName + ": "
            + returnType + " " + methodName
        );

        for (ParameterNode parameter : parameters) {
            parameter.print(indentation + "  ");
        }

        if (body != null) {
            body.print(indentation + "  ");
        }
    }
}
