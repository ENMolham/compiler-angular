package AST;

public class TrueExpression extends Expression {
    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("True");
    }
}
