
package symboltable;

public class Symbol {

    private String name;
    private String kind;
    private String type;
    private String scope;
    private int lineNumber;
    private Object value;

    public Symbol(String name, String kind, String type,
                  String scope, int lineNumber, Object value) {

        this.name = name;
        this.kind = kind;
        this.type = type;
        this.scope = scope;
        this.lineNumber = lineNumber;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getKind() {
        return kind;
    }

    public String getType() {
        return type;
    }

    public String getScope() {
        return scope;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
