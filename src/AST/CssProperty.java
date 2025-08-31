package AST;

public class CssProperty extends ASTNode {
    private String name;
    private String value;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        // إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (name == null && value == null) return;

        printIndent(indent);
        System.out.println("CssProperty:");

        if (name != null) {
            printIndent(indent + "  ");
            System.out.println("Name: " + name);
        }

        if (value != null) {
            printIndent(indent + "  ");
            System.out.println("Value: " + value);
        }
    }
}
