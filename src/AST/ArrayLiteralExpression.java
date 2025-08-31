package AST;

public class ArrayLiteralExpression extends Expression {
    private ArrayLiteral arrayLiteral;

    public ArrayLiteralExpression(ArrayLiteral arrayLiteral) {
        this.arrayLiteral = arrayLiteral;
    }

    public ArrayLiteral getArrayLiteral() {
        return arrayLiteral;
    }

    @Override
    public void print(String indent) {
        if (arrayLiteral == null) {
            return;
        }
        printIndent(indent);
        System.out.println("ArrayLiteralExpression:");
        arrayLiteral.print(indent + "  ");
    }
}
