package AST;

public class ValueNode extends ASTNode {
    private String value; // إعادة تسمية الحقل

    public ValueNode(String value) {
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
            return; // لا تطبع شيء إذا كانت القيمة null
        }

        printIndent(indent);
        System.out.println("ValueNode: " + value);
    }

}
