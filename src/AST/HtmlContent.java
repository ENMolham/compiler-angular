package AST;

import java.util.List;

public class HtmlContent extends ASTNode {
    private List<String> interpolations;
    private String textContent;
    private String identifier;
    private boolean hasColonAfterIdentifier;

    public void setInterpolations(List<String> interpolations) {
        this.interpolations = interpolations;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setHasColonAfterIdentifier(boolean hasColonAfterIdentifier) {
        this.hasColonAfterIdentifier = hasColonAfterIdentifier;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت جميع الخصائص فارغة أو null ولم يكن هناك colon
        if ((interpolations == null || interpolations.isEmpty()) &&
                textContent == null &&
                identifier == null &&
                !hasColonAfterIdentifier) return;

        printIndent(indent);
        System.out.println("HtmlContent {");

        if (interpolations != null && !interpolations.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("Interpolations:");
            for (String interp : interpolations) {
                printIndent(indent + "    ");
                System.out.println(interp);
            }
        }

        if (textContent != null) {
            printIndent(indent + "  ");
            System.out.println("TextContent: " + textContent);
        }

        if (identifier != null) {
            printIndent(indent + "  ");
            System.out.println("Identifier: " + identifier);

            // نطبع colon فقط إذا كان true
            if (hasColonAfterIdentifier) {
                printIndent(indent + "  ");
                System.out.println("HasColonAfterIdentifier: true");
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
