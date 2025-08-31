package AST;

public class ObjectInterface extends Statement {
    private String name;
    private String typeName;
    private ObjectInterfaceBody objectInterfaceBody;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTypeName() {
        return typeName;
    }
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }
    public ObjectInterfaceBody getObjectInterfaceBody() {
        return objectInterfaceBody;
    }
    public void setObjectInterfaceBody(ObjectInterfaceBody objectInterfaceBody) {
        this.objectInterfaceBody = objectInterfaceBody;
    }

    @Override
    public void print(String indent) {
        // إذا كانت كل الخصائص null ولا يوجد جسم، لا نطبع شيئًا
        if (name == null && typeName == null && objectInterfaceBody == null) return;

        printIndent(indent);
        System.out.println("ObjectInterface {");

        String childIndent = indent + "    ";

        if (name != null) {
            printIndent(childIndent);
            System.out.println("name: " + name);
        }

        if (typeName != null) {
            printIndent(childIndent);
            System.out.println("typeName: " + typeName);
        }

        if (objectInterfaceBody != null) {
            printIndent(childIndent);
            System.out.println("objectInterfaceBody:");
            objectInterfaceBody.print(childIndent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
