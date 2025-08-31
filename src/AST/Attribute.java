package AST;

public class Attribute extends ASTNode {
    private String name;
    private String value;
    private String type; // String, Quoted, PropertyBinding, EventBinding, TwoWayBinding, Colon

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("Attribute {");

        if (name != null) System.out.println(indent + "  name: " + name);
        if (value != null) System.out.println(indent + "  value: " + value);
        if (type != null) System.out.println(indent + "  type: " + type);

        printIndent(indent);
        System.out.println("}");
    }

}
