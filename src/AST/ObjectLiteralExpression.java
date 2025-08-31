package AST;

public class ObjectLiteralExpression extends Expression {
    private ObjectLiteral objectLiteral;

    public ObjectLiteralExpression(ObjectLiteral objectLiteral) {
        this.objectLiteral = objectLiteral;
    }

    @Override
    public void print(String indent) {
        if (objectLiteral == null) return; // لا شيء للطباعة إذا كانت null

        // تحقق مما إذا كان ObjectLiteral يحتوي على أي خصائص غير null
        boolean hasNonNull = false;
        for (ObjectProperty prop : objectLiteral.getObjectProperties()) {
            if (prop != null) {
                hasNonNull = true;
                break;
            }
        }
        if (!hasNonNull) return; // لا شيء للطباعة إذا كانت كل الخصائص null

        printIndent(indent);
        System.out.println("ObjectLiteralExpression:");
        objectLiteral.print(indent + "  ");
    }
}
