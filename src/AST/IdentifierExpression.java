package AST;

public class IdentifierExpression extends Expression {
    private String name;

    public IdentifierExpression(String name) {
        this.name = name;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت name فارغة، لا نطبع شيئًا
        if (name == null) return;

        printIndent(indent);
        System.out.println("Identifier: " + name);
    }
}
