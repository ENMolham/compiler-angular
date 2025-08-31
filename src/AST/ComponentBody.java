package AST;

import java.util.ArrayList;
import java.util.List;

public class ComponentBody extends ASTNode {
    private String selector;
    private boolean standalone;
    private HtmlProgram htmlProgram;
    private String templateUrl;
    private ArrayLiteral styleUrls;
    private List<CssProgram> styles = new ArrayList<>();
    private List<String> imports = new ArrayList<>();

    // getters & setters
    public void setSelector(String selector) { this.selector = selector; }
    public void setStandalone(boolean standalone) { this.standalone = standalone; }
    public void setHtmlProgram(HtmlProgram htmlProgram) { this.htmlProgram = htmlProgram; }
    public void setTemplateUrl(String templateUrl) { this.templateUrl = templateUrl; }
    public void setStyleUrls(ArrayLiteral styleUrls) { this.styleUrls = styleUrls; }
    public void addStyle(CssProgram css) { this.styles.add(css); }
    public void addImport(String imp) { this.imports.add(imp); }

    @Override
    public void print(String indent) {
        // تحقق أولاً إذا لم يكن هناك شيء للطباعة
        boolean hasStyles = styles.stream().anyMatch(s -> s != null);
        boolean hasImports = imports.stream().anyMatch(i -> i != null && !i.isEmpty());
        boolean hasHtml = htmlProgram != null;
        boolean hasStyleUrls = styleUrls != null;
        boolean hasSelector = selector != null;

        if (!hasSelector && !hasHtml && !hasStyleUrls && !hasStyles && !hasImports) return;

        printIndent(indent);
        System.out.println("ComponentBody {");

        if (selector != null) {
            printIndent(indent + "  ");
            System.out.println("selector: " + selector);
        }

        printIndent(indent + "  ");
        System.out.println("standalone: " + standalone);

        if (htmlProgram != null) {
            printIndent(indent + "  ");
            System.out.println("template:");
            htmlProgram.print(indent + "    ");
        }

        if (templateUrl != null) {
            printIndent(indent + "  ");
            System.out.println("templateUrl: " + templateUrl);
        }

        if (styleUrls != null) {
            printIndent(indent + "  ");
            System.out.println("styleUrls:");
            styleUrls.print(indent + "    ");
        }

        if (hasStyles) {
            printIndent(indent + "  ");
            System.out.println("styles:");
            for (CssProgram css : styles) {
                if (css != null) css.print(indent + "    ");
            }
        }

        if (hasImports) {
            printIndent(indent + "  ");
            System.out.println("imports: " + imports);
        }

        printIndent(indent);
        System.out.println("}");
    }
}
