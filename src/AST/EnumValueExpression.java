package AST;

public class EnumValueExpression extends Expression {
    private EnumValue enumValue;

    public EnumValueExpression(EnumValue enumValue) {
        this.enumValue = enumValue;
    }

    @Override
    public void print(String indent) {
        // إذا كانت الخاصية null، لا نطبع شيئًا
        if (enumValue == null) return;

        printIndent(indent);
        System.out.println("EnumValueExpression:");
        enumValue.print(indent + "  ");
    }
}
