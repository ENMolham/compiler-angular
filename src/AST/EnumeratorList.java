package AST;

import java.util.ArrayList;
import java.util.List;

public class EnumeratorList extends ASTNode {
    private final List<String> enumerators = new ArrayList<>();

    public void addEnumerator(String name) {
        this.enumerators.add(name);
    }

    public List<String> getEnumerators() {
        return enumerators;
    }

    @Override
    public void print(String indent) {
        // إذا كانت القائمة فارغة، لا نطبع شيئًا
        if (enumerators.isEmpty()) return;

        printIndent(indent);
        System.out.println("EnumeratorList {");
        String childIndent = indent + "    ";
        for (String enumName : enumerators) {
            printIndent(childIndent);
            System.out.println("- " + enumName);
        }
        printIndent(indent);
        System.out.println("}");
    }
}
