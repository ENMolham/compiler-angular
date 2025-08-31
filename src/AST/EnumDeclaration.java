package AST;

public class EnumDeclaration extends Statement {
    private String name;                   // الاسم من IDENTIFIER
    private EnumeratorList enumeratorList; // القائمة

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EnumeratorList getEnumeratorList() {
        return enumeratorList;
    }

    public void setEnumeratorList(EnumeratorList enumeratorList) {
        this.enumeratorList = enumeratorList;
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت جميع الخصائص null، لا نطبع شيئًا
        if (name == null && enumeratorList == null) return;

        printIndent(indent);
        System.out.println("EnumDeclaration {");
        String childIndent = indent + "    ";

        if (name != null) {
            printIndent(childIndent);
            System.out.println("name: " + name);
        }

        if (enumeratorList != null) {
            printIndent(childIndent);
            System.out.println("EnumeratorList:");
            enumeratorList.print(childIndent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
