package AST;

public class ExpressionStatement extends Statement {
    private Expression expression;

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void print(String indent) {
        // إذا كانت الخاصية null، لا نطبع شيئًا
        if (expression == null) return;

        printIndent(indent);
        System.out.println("ExpressionStatement");
        expression.print(indent + "  ");
    }
}
