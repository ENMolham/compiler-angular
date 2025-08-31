package AST;

public class VariableDeclarationExpression extends Expression {
    private VariableDeclaration variableDeclaration;

    public VariableDeclarationExpression(VariableDeclaration variableDeclaration) {
        this.variableDeclaration = variableDeclaration;
    }

    @Override
    public void print(String indent) {
        if (variableDeclaration == null) {
            return;
        }
        printIndent(indent);
        System.out.println("VariableDeclaration:");
        variableDeclaration.print(indent + "  ");
    }

}
