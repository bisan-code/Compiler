
package ast.declarations;

import ast.base.ASTNode;

public class PackageNode extends ASTNode {

    private String packageName;

    public PackageNode(String packageName, int lineNumber) {
        super("Package", lineNumber);
        this.packageName = packageName;
    }

    public String getPackageName() {
        return packageName;
    }

    @Override
    public void print(String indentation) {
        System.out.println(
            indentation + nodeName + ": " + packageName
        );
    }
}
