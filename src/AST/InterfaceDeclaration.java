package AST;

public class InterfaceDeclaration extends Statement {
    private String identifier;
    private Block block;

    public String getIdentifier() {
        return identifier;
    }
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    public Block getBlock() {
        return block;
    }
    public void setBlock(Block block) {
        this.block = block;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كان كل شيء فارغ، لا نطبع شيئًا
        if (identifier == null && block == null) return;

        printIndent(indent);
        System.out.println("InterfaceDeclaration {");

        String childIndent = indent + "    ";

        if (identifier != null) {
            printIndent(childIndent);
            System.out.println("identifier: " + identifier);
        }

        if (block != null) {
            printIndent(childIndent);
            System.out.println("block:");
            block.print(childIndent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
