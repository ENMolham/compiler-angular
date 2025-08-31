package AST;

public class FunctionDeclaration extends Statement {
    private String name; // اسم الدالة أو المتغير
    private String objectName;
    private boolean isArrowFunction;
    private boolean isAssignment;

    private ParameterList parameterList;
    private Type type;
    private Block block;
    private Expression expression;

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getObjectName() { return objectName; }
    public void setObjectName(String objectName) { this.objectName = objectName; }
    public boolean isArrowFunction() { return isArrowFunction; }
    public void setArrowFunction(boolean arrowFunction) { isArrowFunction = arrowFunction; }
    public boolean isAssignment() { return isAssignment; }
    public void setAssignment(boolean assignment) { isAssignment = assignment; }
    public ParameterList getParameterList() { return parameterList; }
    public void setParameterList(ParameterList parameterList) { this.parameterList = parameterList; }
    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }
    public Block getBlock() { return block; }
    public void setBlock(Block block) { this.block = block; }
    public Expression getExpression() { return expression; }
    public void setExpression(Expression expression) { this.expression = expression; }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت جميع الخصائص null أو false، لا نطبع شيئًا
        if (name == null && objectName == null && !isArrowFunction && !isAssignment
                && type == null && parameterList == null && block == null && expression == null) return;

        printIndent(indent);
        System.out.println("FunctionDeclaration {");

        String childIndent = indent + "    ";

        if (name != null) {
            printIndent(childIndent);
            System.out.println("name: " + name);
        }

        if (objectName != null) {
            printIndent(childIndent);
            System.out.println("objectName: " + objectName);
        }

        // نطبع القيم البوليانية فقط إذا كانت true لتقليل الفوضى
        if (isArrowFunction) {
            printIndent(childIndent);
            System.out.println("isArrowFunction: true");
        }

        if (isAssignment) {
            printIndent(childIndent);
            System.out.println("isAssignment: true");
        }

        if (type != null) {
            printIndent(childIndent);
            System.out.println("type:");
            type.print(childIndent + "    ");
        }

        if (parameterList != null) {
            printIndent(childIndent);
            System.out.println("parameterList:");
            parameterList.print(childIndent + "    ");
        }

        if (block != null) {
            printIndent(childIndent);
            System.out.println("block:");
            block.print(childIndent + "    ");
        }

        if (expression != null) {
            printIndent(childIndent);
            System.out.println("expression:");
            expression.print(childIndent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
