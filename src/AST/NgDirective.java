package AST;

public class NgDirective extends ASTNode {
    private String directiveName;
    private String directiveValue;

    public String getDirectiveName() {
        return directiveName;
    }

    public void setDirectiveName(String directiveName) {
        this.directiveName = directiveName;
    }

    public String getDirectiveValue() {
        return directiveValue;
    }

    public void setDirectiveValue(String directiveValue) {
        this.directiveValue = directiveValue;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (directiveName == null && directiveValue == null) return;

        printIndent(indent);
        System.out.println("NgDirective:");

        if (directiveName != null) {
            printIndent(indent + "  ");
            System.out.println("DirectiveName: " + directiveName);
        }

        if (directiveValue != null) {
            printIndent(indent + "  ");
            System.out.println("DirectiveValue: " + directiveValue);
        }
    }
}
