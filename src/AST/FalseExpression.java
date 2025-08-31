package AST;

public class FalseExpression extends Expression {
    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("False");
    }
}
