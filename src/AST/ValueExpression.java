package AST;

public class ValueExpression extends Expression {
    private String value;

    public ValueExpression(String value) {
        this.value = value;
    }

    @Override
    public void print(String indent) {
        if (value == null) {
            return; // لا تطبع شيء إذا كانت القيمة null
        }

        printIndent(indent);
        System.out.println("Value: " + value);
    }

}
