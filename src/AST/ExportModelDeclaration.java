package AST;

public class ExportModelDeclaration extends Statement {
    private String exportedType; // CLASS, FUNCTION, CONST, INTERFACE, ENUM
    private String exportedName;
    private String exportedIdentifierType; // النوع بعد COLON (اختياري)
    private Expression expression; // ASSIGN expression (اختياري)
    private ClassDeclaration classDeclaration; // في حالة export class

    // getters و setters
    public String getExportedType() { return exportedType; }
    public void setExportedType(String exportedType) { this.exportedType = exportedType; }

    public String getExportedName() { return exportedName; }
    public void setExportedName(String exportedName) { this.exportedName = exportedName; }

    public String getExportedIdentifierType() { return exportedIdentifierType; }
    public void setExportedIdentifierType(String exportedIdentifierType) { this.exportedIdentifierType = exportedIdentifierType; }

    public Expression getExpression() { return expression; }
    public void setExpression(Expression expression) { this.expression = expression; }

    public ClassDeclaration getClassDeclaration() { return classDeclaration; }
    public void setClassDeclaration(ClassDeclaration classDeclaration) { this.classDeclaration = classDeclaration; }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (exportedType == null && exportedName == null && exportedIdentifierType == null
                && expression == null && classDeclaration == null) return;

        printIndent(indent);
        System.out.println("ExportModelDeclaration {");

        if (exportedType != null) {
            printIndent(indent + "  ");
            System.out.println("ExportedType: " + exportedType);
        }
        if (exportedName != null) {
            printIndent(indent + "  ");
            System.out.println("ExportedName: " + exportedName);
        }
        if (exportedIdentifierType != null) {
            printIndent(indent + "  ");
            System.out.println("ExportedIdentifierType: " + exportedIdentifierType);
        }
        if (expression != null) {
            printIndent(indent + "  ");
            System.out.println("Expression:");
            expression.print(indent + "    ");
        }
        if (classDeclaration != null) {
            printIndent(indent + "  ");
            System.out.println("ClassDeclaration:");
            classDeclaration.print(indent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
