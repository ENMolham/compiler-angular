package AST;

public abstract class Declaration extends Statement {

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println(getClass().getSimpleName());
    }
}

