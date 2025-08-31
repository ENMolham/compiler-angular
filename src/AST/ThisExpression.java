package AST;

public class ThisExpression extends Expression {
    private ThisStatement thisStatement;

    public ThisExpression(ThisStatement thisStatement) {
        this.thisStatement = thisStatement;
    }

    @Override
    public void print(String indent) {
        if (thisStatement == null) {
            return; // ما يطبع شيء إذا null
        }
        printIndent(indent);
        System.out.println("ThisExpression:");
        thisStatement.print(indent + "  ");
    }

}
