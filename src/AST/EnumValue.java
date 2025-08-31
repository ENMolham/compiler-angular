package AST;

public class EnumValue extends ASTNode {
    private String enumName;
    private String valueName;

    public void setEnumName(String enumName) {
        this.enumName = enumName;
    }

    public void setValueName(String valueName) {
        this.valueName = valueName;
    }

    public String getEnumName() {
        return enumName;
    }

    public String getValueName() {
        return valueName;
    }

    @Override
    public void print(String indent) {
        // إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (enumName == null && valueName == null) return;

        printIndent(indent);
        System.out.println("EnumValue {");
        String childIndent = indent + "    ";

        if (enumName != null) {
            printIndent(childIndent);
            System.out.println("EnumName: " + enumName);
        }

        if (valueName != null) {
            printIndent(childIndent);
            System.out.println("ValueName: " + valueName);
        }

        printIndent(indent);
        System.out.println("}");
    }
}
