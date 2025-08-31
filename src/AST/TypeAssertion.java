package AST;

public class TypeAssertion extends ASTNode {
    private Type type;           // النوع الموجود في AS أو OPEN_TAG ... CLOUSE_TAG
    private String identifier;   // يمثل الـ IDENTIFIER الأول أو الأخير حسب المسار
    private String member;       // يمثل IDENTIFIER بعد النقطة
    private boolean isAsSyntax;  // true إذا كان المسار AS، false إذا كان OPEN_TAG ... CLOUSE_TAG

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getMember() {
        return member;
    }

    public void setMember(String member) {
        this.member = member;
    }

    public boolean isAsSyntax() {
        return isAsSyntax;
    }

    public void setAsSyntax(boolean asSyntax) {
        isAsSyntax = asSyntax;
    }

    @Override
    public void print(String indent) {
        boolean hasContent = type != null || identifier != null || member != null;

        if (!hasContent) {
            return; // لا تطبع أي شيء إذا كانت جميع الحقول null
        }

        printIndent(indent);
        System.out.println("TypeAssertion {");
        String childIndent = indent + "    ";

        if (type != null) {
            printIndent(childIndent);
            System.out.println("type:");
            type.print(childIndent + "    ");
        }

        if (identifier != null) {
            printIndent(childIndent);
            System.out.println("identifier: " + identifier);
        }

        if (member != null) {
            printIndent(childIndent);
            System.out.println("member: " + member);
        }

        printIndent(childIndent);
        System.out.println("syntaxType: " + (isAsSyntax ? "AS" : "OPEN_TAG"));

        printIndent(indent);
        System.out.println("}");
    }


}
