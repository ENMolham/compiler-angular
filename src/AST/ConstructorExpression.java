package AST;

public class ConstructorExpression extends Expression {
    private ConstructorDeclaration constructor;

    public ConstructorExpression(ConstructorDeclaration constructor) {
        this.constructor = constructor;
    }

    @Override
    public void print(String indent) {
        // إذا كانت الخاصية null، لا نطبع شيئًا
        if (constructor == null) return;

        printIndent(indent);
        System.out.println("ConstructorExpression:");
        constructor.print(indent + "  ");
    }
}
