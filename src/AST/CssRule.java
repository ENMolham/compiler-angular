package AST;

import java.util.ArrayList;
import java.util.List;

public class CssRule extends ASTNode {
    private Selector selector;
    private List<CssProperty> cssProperties = new ArrayList<>();
    private CallFunctios callFunctios;

    public Selector getSelector() {
        return selector;
    }

    public void setSelector(Selector selector) {
        this.selector = selector;
    }

    public void setCssProperties(List<CssProperty> cssProperties) {
        this.cssProperties = cssProperties;
    }

    public void setCallFunctios(CallFunctios callFunctios) {
        this.callFunctios = callFunctios;
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت جميع الخصائص null والقوائم فارغة، لا نطبع شيئًا
        boolean hasProperties = cssProperties.stream().anyMatch(prop -> prop != null);
        if (selector == null && !hasProperties && callFunctios == null) return;

        printIndent(indent);
        System.out.println("CssRule {");

        if (selector != null) {
            printIndent(indent + "  ");
            System.out.println("Selector:");
            selector.print(indent + "    ");
        }

        if (hasProperties) {
            printIndent(indent + "  ");
            System.out.println("CssProperties:");
            for (CssProperty prop : cssProperties) {
                if (prop != null) prop.print(indent + "    ");
            }
        }

        if (callFunctios != null) {
            printIndent(indent + "  ");
            System.out.println("CallFunctios:");
            callFunctios.print(indent + "    ");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
