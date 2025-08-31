package AST;

public class ClassBody extends ASTNode {
    private VariableDeclaration variableDeclaration;
    private FunctionDeclaration functionDeclaration;
    private ConstructorDeclaration constructorDeclaration;

    public void setVariableDeclaration(VariableDeclaration variableDeclaration) {
        this.variableDeclaration = variableDeclaration;
    }

    public void setFunctionDeclaration(FunctionDeclaration functionDeclaration) {
        this.functionDeclaration = functionDeclaration;
    }

    public void setConstructorDeclaration(ConstructorDeclaration constructorDeclaration) {
        this.constructorDeclaration = constructorDeclaration;
    }

    @Override
    public void print(String indent) {
        // إذا كانت كل الخصائص null، لا نطبع شيئًا
        if (variableDeclaration == null && functionDeclaration == null && constructorDeclaration == null) return;

        printIndent(indent);
        System.out.println("ClassBody {");
        String childIndent = indent + "    ";

        if (variableDeclaration != null) {
            printIndent(childIndent);
            System.out.println("VariableDeclaration:");
            variableDeclaration.print(childIndent + "    ");
        }

        if (functionDeclaration != null) {
            printIndent(childIndent);
            System.out.println("FunctionDeclaration:");
            functionDeclaration.print(childIndent + "    ");
        }

        if (constructorDeclaration != null) {
            printIndent(childIndent);
            System.out.println("ConstructorDeclaration:");
            constructorDeclaration.print(childIndent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
