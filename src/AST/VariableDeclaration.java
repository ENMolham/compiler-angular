package AST;

public class VariableDeclaration extends Statement {
    private String name;
    private String modifier; // LET, CONST, PUBLIC, etc.
    private boolean isThisReference;
    private String thisTargetName;// للحالة SDoLar
    private Type type;
    private Expression expression;
    private ArrayLiteral arrayLiteral;
    private TupleLiteral tupleLiteral;
    private EnumValue enumValue;
    private TypeAssertion typeAssertion;
    private Decorator decorator;

    // getters و setters

    public String getThisTargetName() { return thisTargetName; }
    public void setThisTargetName(String thisTargetName) { this.thisTargetName = thisTargetName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModifier() { return modifier; }
    public void setModifier(String modifier) { this.modifier = modifier; }

    public boolean isThisReference() { return isThisReference; }
    public void setThisReference(boolean thisReference) { isThisReference = thisReference; }

    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }

    public Expression getExpression() { return expression; }
    public void setExpression(Expression expression) { this.expression = expression; }

    public ArrayLiteral getArrayLiteral() { return arrayLiteral; }
    public void setArrayLiteral(ArrayLiteral arrayLiteral) { this.arrayLiteral = arrayLiteral; }

    public TupleLiteral getTupleLiteral() { return tupleLiteral; }
    public void setTupleLiteral(TupleLiteral tupleLiteral) { this.tupleLiteral = tupleLiteral; }

    public EnumValue getEnumValue() { return enumValue; }
    public void setEnumValue(EnumValue enumValue) { this.enumValue = enumValue; }

    public TypeAssertion getTypeAssertion() { return typeAssertion; }
    public void setTypeAssertion(TypeAssertion typeAssertion) { this.typeAssertion = typeAssertion; }

    public Decorator getDecorator() { return decorator; }
    public void setDecorator(Decorator decorator) { this.decorator = decorator; }

    @Override
    public void print(String indent) {
        // إذا كانت كل الحقول فارغة أو null، لا تطبع شيء
        if (modifier == null && name == null && !isThisReference && thisTargetName == null
                && type == null && expression == null && arrayLiteral == null
                && tupleLiteral == null && enumValue == null && typeAssertion == null
                && decorator == null) {
            return;
        }

        printIndent(indent);
        System.out.println("VariableDeclaration {");

        if (modifier != null) {
            printIndent(indent + "  ");
            System.out.println("Modifier: " + modifier);
        }

        if (name != null) {
            printIndent(indent + "  ");
            System.out.println("Name: " + name);
        }

        if (isThisReference) {
            printIndent(indent + "  ");
            System.out.println("ThisReference: true");
        }

        if (thisTargetName != null) {
            printIndent(indent + "  ");
            System.out.println("ThisTargetName: " + thisTargetName);
        }

        if (type != null) {
            printIndent(indent + "  ");
            System.out.println("Type:");
            type.print(indent + "    ");
        }

        if (expression != null) {
            printIndent(indent + "  ");
            System.out.println("Expression:");
            expression.print(indent + "    ");
        }

        if (arrayLiteral != null) {
            printIndent(indent + "  ");
            System.out.println("ArrayLiteral:");
            arrayLiteral.print(indent + "    ");
        }

        if (tupleLiteral != null) {
            printIndent(indent + "  ");
            System.out.println("TupleLiteral:");
            tupleLiteral.print(indent + "    ");
        }

        if (enumValue != null) {
            printIndent(indent + "  ");
            System.out.println("EnumValue:");
            enumValue.print(indent + "    ");
        }

        if (typeAssertion != null) {
            printIndent(indent + "  ");
            System.out.println("TypeAssertion:");
            typeAssertion.print(indent + "    ");
        }

        if (decorator != null) {
            printIndent(indent + "  ");
            System.out.println("Decorator:");
            decorator.print(indent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }


}
