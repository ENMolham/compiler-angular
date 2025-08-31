package AST;

public class ReturnStatement extends Statement {
    private Expression expression;

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void print(String indent) {
        if (expression == null) {
            return; // لا يطبع أي شيء إذا لم يكن هناك expression
        }

        printIndent(indent);
        System.out.println("ReturnStatement {");

        String childIndent = indent + "  ";
        printIndent(childIndent);
        System.out.println("Expression:");
        expression.print(childIndent + "  ");

        printIndent(indent);
        System.out.println("}");
    }

}
