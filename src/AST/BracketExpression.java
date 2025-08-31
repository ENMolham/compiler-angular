package AST;

public class BracketExpression extends Expression {
    private Expression object;
    private Expression index;

    public BracketExpression(Expression object, Expression index) {
        this.object = object;
        this.index = index;
    }

    @Override
    public void print(String indent) {
        if (object == null && index == null) return;

        printIndent(indent);
        System.out.println("BracketExpression:");

        if (object != null) {
            object.print(indent + "  ");
        }

        if (index != null) {
            index.print(indent + "  ");
        }
    }
}
