package AST;

public class DotIdentifierExpression extends Expression {
    private Expression object;
    private String property;

    public DotIdentifierExpression(Expression object, String property) {
        this.object = object;
        this.property = property;
    }

    @Override
    public void print(String indent) {
        // إذا كانت كل الخصائص null، لا نطبع شيئًا
        if (object == null && (property == null || property.isEmpty())) return;

        printIndent(indent);
        if (property != null) {
            System.out.println("DotIdentifier: ." + property);
        }

        if (object != null) {
            object.print(indent + "  ");
        }
    }
}
