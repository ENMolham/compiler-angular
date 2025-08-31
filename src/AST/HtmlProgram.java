package AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlProgram extends ASTNode {
    private List<HtmlElement> elements = new ArrayList<>();

    public void addHtmlElement(HtmlElement element) {
        this.elements.add(element);
    }

    public List<HtmlElement> getElements() {
        return elements;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت القائمة فارغة، لا نطبع شيئًا
        if (elements.isEmpty()) return;

        printIndent(indent);
        System.out.println("HtmlProgram {");

        for (HtmlElement element : elements) {
            if (element != null) {
                element.print(indent + "  ");
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
