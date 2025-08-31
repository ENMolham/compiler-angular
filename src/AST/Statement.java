package AST;

public abstract class Statement extends ASTNode {

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println(this.getClass().getSimpleName());
    }
}
