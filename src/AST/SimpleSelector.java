package AST;

public class SimpleSelector extends ASTNode {
    private String value;
    private String type; // class, id, identifier, element, log, as

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public void print(String indent) {
        if (value == null && type == null) {
            return; // لا يطبع شيء إذا كان كل من value و type فارغ
        }

        printIndent(indent);
        System.out.print("SimpleSelector: ");
        if (value != null) {
            System.out.print(value);
        }
        if (type != null) {
            System.out.print(" (Type: " + type + ")");
        }
        System.out.println();
    }

}
