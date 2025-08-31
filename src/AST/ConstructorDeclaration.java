package AST;

public class ConstructorDeclaration extends ASTNode {
    private ParameterList parameterList;
    private Block block;

    public ParameterList getParameterList() {
        return parameterList;
    }

    public void setParameterList(ParameterList parameterList) {
        this.parameterList = parameterList;
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    @Override
    public void print(String indent) {
        // إذا كانت كل الخصائص null، لا نطبع شيئًا
        if (parameterList == null && block == null) return;

        printIndent(indent);
        System.out.println("ConstructorDeclaration:");

        if (parameterList != null) {
            printIndent(indent + "  ");
            System.out.println("ParameterList:");
            parameterList.print(indent + "    ");
        }

        if (block != null) {
            printIndent(indent + "  ");
            System.out.println("Block:");
            block.print(indent + "    ");
        }
    }
}
