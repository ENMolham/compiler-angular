package AST;

public class ObjectProperty extends ASTNode {
    private String key;
    private String value;
    private ThisStatement thisStatement;
    private ArrayLiteral arrayLiteral;

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public ThisStatement getThisStatement() { return thisStatement; }
    public void setThisStatement(ThisStatement thisStatement) { this.thisStatement = thisStatement; }

    public ArrayLiteral getArrayLiteral() { return arrayLiteral; }
    public void setArrayLiteral(ArrayLiteral arrayLiteral) { this.arrayLiteral = arrayLiteral; }

    @Override
    public void print(String indent) {
        // لا تطبع شيء إذا كانت كل الحقول فارغة
        if (value == null && thisStatement == null && arrayLiteral == null) {
            return;
        }

        printIndent(indent);
        System.out.print(key + ": ");
        if (value != null) {
            System.out.println(value); // value نص
        } else if (thisStatement != null) {
            System.out.println();
            thisStatement.print(indent + "  ");
        } else if (arrayLiteral != null) {
            System.out.println();
            arrayLiteral.print(indent + "  ");
        }
    }
}
