package AST;

public class TupleLiteralExpression extends Expression {
    private TupleLiteral tupleLiteral;

    public TupleLiteralExpression(TupleLiteral tupleLiteral) {
        this.tupleLiteral = tupleLiteral;
    }

    @Override
    public void print(String indent) {
        if (tupleLiteral == null) {
            return; // Silent إذا null
        }

        printIndent(indent);
        System.out.println("TupleLiteralExpression:");
        tupleLiteral.print(indent + "  ");
    }

}
