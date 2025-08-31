package AST;

public class NotExpression extends Expression {
    private Expression expression;

    public NotExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void print(String indent) {
        // إذا كان التعبير null، لا نطبع شيئًا
        if (expression == null) return;

        printIndent(indent);
        System.out.println("NotExpression");
        expression.print(indent + "  ");
    }
}
