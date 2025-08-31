package AST;

public class BooleanExpression extends Expression {
    private Boolean value; // ملاحظة: الآن يمكن أن يكون null

    public BooleanExpression(Boolean value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        if (value == null) return;

        printIndent(indent);
        System.out.println("Boolean: " + value);
    }
}
