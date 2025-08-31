package AST;

public class SpreadElement extends ASTNode {
    private String identifier;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public void print(String indent) {
        if (identifier == null) {
            return; // لا يطبع أي شيء إذا كان identifier فارغ
        }

        printIndent(indent);
        System.out.println("SpreadElement:");
        printIndent(indent + "  ");
        System.out.println("Identifier: " + identifier);
    }

}
