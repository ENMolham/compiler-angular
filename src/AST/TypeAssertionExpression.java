package AST;

public class TypeAssertionExpression extends Expression {
    private TypeAssertion typeAssertion;

    public TypeAssertionExpression(TypeAssertion typeAssertion) {
        this.typeAssertion = typeAssertion;
    }

    public TypeAssertion getTypeAssertion() {
        return typeAssertion;
    }

    public void setTypeAssertion(TypeAssertion typeAssertion) {
        this.typeAssertion = typeAssertion;
    }

    @Override
    public void print(String indent) {
        if (typeAssertion == null) {
            return; // لا تفعل أي شيء إذا كان null
        }
        printIndent(indent);
        System.out.println("TypeAssertionExpression:");
        typeAssertion.print(indent + "  ");
    }

}
