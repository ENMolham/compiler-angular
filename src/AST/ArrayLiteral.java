package AST;

import java.util.ArrayList;
import java.util.List;

public class ArrayLiteral extends ASTNode {
    private final List<ASTNode> elements = new ArrayList<>();

    public List<ASTNode> getElements() {
        return elements;
    }

    public void addElement(ASTNode element) {
        this.elements.add(element);
    }

    @Override
    public void print(String indent) {
        if (elements == null || elements.isEmpty()) {
            return;
        }
        printIndent(indent);
        System.out.println("ArrayLiteral [");

        for (ASTNode elem : elements) {
            if (elem != null) {
                elem.print(indent + "  ");
            }
        }
        printIndent(indent);
        System.out.println("]");
    }

}
