package AST;

import java.util.List;

public class Type extends ASTNode {
    private String name;             // NUMBER, STRING, BOOLEAN, VOID, IDENTIFIER, ANY, ENUM
    private Type innerType;          // للـ array generic أو number[]
    private List<Type> tupleTypes;   // للـ tuple types

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Type getInnerType() {
        return innerType;
    }
    public void setInnerType(Type innerType) {
        this.innerType = innerType;
    }

    public List<Type> getTupleTypes() {
        return tupleTypes;
    }
    public void setTupleTypes(List<Type> tupleTypes) {
        this.tupleTypes = tupleTypes;
    }

    @Override
    public void print(String indent) {
        if (name == null && innerType == null && (tupleTypes == null || tupleTypes.isEmpty())) {
            return; // Silent إذا مافي أي معلومات
        }

        printIndent(indent);
        System.out.println("Type: " + (name != null ? name : "(anonymous)"));

        if (innerType != null) {
            printIndent(indent + "  ");
            System.out.println("InnerType:");
            innerType.print(indent + "    ");
        }

        if (tupleTypes != null && !tupleTypes.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("TupleTypes:");
            for (Type t : tupleTypes) {
                t.print(indent + "    ");
            }
        }
    }

}
