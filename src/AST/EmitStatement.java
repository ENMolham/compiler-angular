package AST;

public class EmitStatement extends Statement {
    private String identifier;              // يمثّل IDENTIFIER قبل emit
    private ObjectLiteral objectLiteral;    // يمثّل objectLiteral داخل الأقواس

    public String getIdentifier() {
        return identifier;
    }
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public ObjectLiteral getObjectLiteral() {
        return objectLiteral;
    }
    public void setObjectLiteral(ObjectLiteral objectLiteral) {
        this.objectLiteral = objectLiteral;
    }

    @Override
    public void print(String indent) {
        // إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (identifier == null && objectLiteral == null) return;

        printIndent(indent);
        System.out.println("EmitStatement");

        if (identifier != null) {
            printIndent(indent + "  ");
            System.out.println("Identifier: " + identifier);
        }

        if (objectLiteral != null) {
            printIndent(indent + "  ");
            System.out.println("ObjectLiteral:");
            objectLiteral.print(indent + "    ");
        }
    }
}
