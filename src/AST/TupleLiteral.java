package AST;

import java.util.ArrayList;
import java.util.List;

public class TupleLiteral extends ASTNode {
    private final List<String> values = new ArrayList<>();

    public List<String> getValues() {
        return values;
    }

    public void setValues(List<String> values) {
        this.values.clear();
        if (values != null) {
            this.values.addAll(values);
        }
    }

    public void addValue(String value) {
        this.values.add(value);
    }

    @Override
    public void print(String indent) {
        if (values.isEmpty()) {
            return; // ما يطبع شيء إذا القائمة فاضية
        }

        printIndent(indent);
        System.out.println("TupleLiteral [");

        for (String value : values) {
            if (value != null) {
                printIndent(indent + "  ");
                System.out.println(value);
            }
        }

        printIndent(indent);
        System.out.println("]");
    }

}
