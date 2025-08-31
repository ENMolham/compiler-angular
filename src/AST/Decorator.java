package AST;

public class Decorator extends ASTNode { // أو extends Statement إذا كان Statement يرث ASTNode
    private Type type;
    private String decoratorName;
    private String targetName;
    private String className;

    // getters و setters
    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }

    public String getDecoratorName() { return decoratorName; }
    public void setDecoratorName(String decoratorName) { this.decoratorName = decoratorName; }

    public String getTargetName() { return targetName; }
    public void setTargetName(String targetName) { this.targetName = targetName; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (type == null && decoratorName == null && targetName == null && className == null) return;

        printIndent(indent);
        System.out.println("Decorator {");

        if (type != null) {
            printIndent(indent + "  ");
            System.out.println("Type:");
            type.print(indent + "    ");
        }
        if (decoratorName != null) {
            printIndent(indent + "  ");
            System.out.println("DecoratorName: " + decoratorName);
        }
        if (targetName != null) {
            printIndent(indent + "  ");
            System.out.println("TargetName: " + targetName);
        }
        if (className != null) {
            printIndent(indent + "  ");
            System.out.println("ClassName: " + className);
        }

        printIndent(indent);
        System.out.println("}");
    }
}
