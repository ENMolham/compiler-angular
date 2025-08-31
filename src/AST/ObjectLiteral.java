package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectLiteral extends ASTNode {
    private List<ObjectProperty> objectProperties = new ArrayList<>();

    public List<ObjectProperty> getObjectProperties() {
        return objectProperties;
    }

    public void setObjectProperties(List<ObjectProperty> objectProperties) {
        this.objectProperties = objectProperties;
    }

    @Override
    public void print(String indent) {
        // إذا كانت القائمة فارغة أو جميع العناصر null لا تطبع شيء
        boolean hasNonNull = false;
        for (ObjectProperty prop : objectProperties) {
            if (prop != null) {
                hasNonNull = true;
                break;
            }
        }
        if (!hasNonNull) return;

        printIndent(indent);
        System.out.println("ObjectLiteral {");
        for (ObjectProperty prop : objectProperties) {
            if (prop != null) {
                prop.print(indent + "  ");
            }
        }
        printIndent(indent);
        System.out.println("}");
    }
}
