package AST;

public class StringNode extends ASTNode {
    private String value; // إعادة تسمية الحقل

    public StringNode(String value) {
        super();
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        if (value == null) {
            return; // لا يطبع شيء إذا القيمة null
        }
        printIndent(indent);
        System.out.println("ValueNode: \"" + value + "\"");
    }

}
