package AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlElement extends ASTNode {
    private String tagName;
    private final List<Attribute> attributes = new ArrayList<>();
    private final List<NgDirective> ngDirectives = new ArrayList<>();
    private final List<ASTNode> children = new ArrayList<>(); // htmlElement أو htmlContent

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }
    public void addAttribute(Attribute attr) {
        this.attributes.add(attr);
    }
    public void addNgDirective(NgDirective dir) {
        this.ngDirectives.add(dir);
    }
    public void addChild(ASTNode child) {
        this.children.add(child);
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كان كل شيء فارغ أو null، لا نطبع شيئًا
        if (tagName == null && attributes.isEmpty() && ngDirectives.isEmpty() && children.isEmpty()) return;

        printIndent(indent);
        System.out.println("HtmlElement {");

        if (tagName != null) {
            printIndent(indent + "  ");
            System.out.println("tagName: " + tagName);
        }

        if (!attributes.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("attributes:");
            for (Attribute attr : attributes) {
                attr.print(indent + "    ");
            }
        }

        if (!ngDirectives.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("ngDirectives:");
            for (NgDirective dir : ngDirectives) {
                dir.print(indent + "    ");
            }
        }

        if (!children.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("children:");
            for (ASTNode child : children) {
                child.print(indent + "    ");
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
