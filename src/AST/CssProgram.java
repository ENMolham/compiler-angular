package AST;

import java.util.ArrayList;
import java.util.List;

public class CssProgram extends Statement {
    private List<CssRule> cssRules = new ArrayList<>();

    public void setCssRules(List<CssRule> cssRules) {
        this.cssRules = cssRules;
    }

    public List<CssRule> getCssRules() {
        return cssRules;
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت القائمة فارغة أو كل العناصر null، لا نطبع شيئًا
        boolean hasRules = cssRules.stream().anyMatch(rule -> rule != null);
        if (!hasRules) return;

        printIndent(indent);
        System.out.println("CssProgram:");
        for (CssRule rule : cssRules) {
            if (rule != null) {
                rule.print(indent + "  "); // التدرج لكل CssRule
            }
        }
    }
}
