package AST;

import java.util.ArrayList;
import java.util.List;

public class Selector extends ASTNode {
    private List<SimpleSelector> simpleSelectors = new ArrayList<>();
    private String type; // يمكن الاحتفاظ بها إذا كنت تريد تصنيف الـ selector

    public List<SimpleSelector> getSimpleSelectors() {
        return simpleSelectors;
    }

    public void setSimpleSelectors(List<SimpleSelector> simpleSelectors) {
        this.simpleSelectors = simpleSelectors;
    }

    public void addSimpleSelector(SimpleSelector simpleSelector) {
        this.simpleSelectors.add(simpleSelector);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public void print(String indent) {
        if (simpleSelectors == null || simpleSelectors.isEmpty()) {
            return; // لا يطبع أي شيء
        }

        printIndent(indent);
        System.out.println("Selector {");

        String childIndent = indent + "  ";
        for (SimpleSelector ss : simpleSelectors) {
            if (ss != null) {
                ss.print(childIndent);
            }
        }

        if (type != null) {
            printIndent(childIndent);
            System.out.println("Type: " + type);
        }

        printIndent(indent);
        System.out.println("}");
    }

}
