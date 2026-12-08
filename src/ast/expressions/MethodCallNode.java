
package ast.expressions;

import ast.base.ASTNode;
import java.util.ArrayList;
import java.util.List;

public class MethodCallNode extends ASTNode {

    private ASTNode target;
    private String methodName;
    private List<ASTNode> arguments;

    public MethodCallNode(
        ASTNode target,
        String methodName,
        int lineNumber
    ) {
        super("MethodCall", lineNumber);

        this.target = target;
        this.methodName = methodName;
        this.arguments = new ArrayList<>();
    }

    public ASTNode getTarget() {
        return target;
    }

    public String getMethodName() {
        return methodName;
    }

    public List<ASTNode> getArguments() {
        return arguments;
    }

    public void addArgument(ASTNode argument) {
        arguments.add(argument);
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + methodName
        );

        if (target != null) {
            System.out.println(indentation + "  Target:");
            target.print(indentation + "    ");
        }

        if (!arguments.isEmpty()) {
            System.out.println(indentation + "  Arguments:");

            for (ASTNode argument : arguments) {
                argument.print(indentation + "    ");
            }
        }
    }
}
