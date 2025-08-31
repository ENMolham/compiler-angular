package AST;

public class OrExpression extends Expression {
    private Expression left;
    private Expression right;

    public OrExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public void print(String indent) {
        // إذا كان كلا الطرفين null فلا نطبع شيء
        if (left == null && right == null) {
            return;
        }

        printIndent(indent);
        System.out.println("OrExpression");

        if (left != null) {
            left.print(indent + "  ");
        }
        if (right != null) {
            right.print(indent + "  ");
        }
    }
}
