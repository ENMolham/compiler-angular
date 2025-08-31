package AST;

import java.util.ArrayList;
import java.util.List;

public class ImportModelDeclaration extends Statement {
    private List<String> imports = new ArrayList<>();
    private String from;

    public List<String> getImports() { return imports; }
    public void setImports(List<String> imports) { this.imports = imports; }
    public void addImport(String imp) { this.imports.add(imp); }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت القائمة فارغة و from == null، لا نطبع شيئًا
        if (imports.isEmpty() && from == null) return;

        printIndent(indent);
        System.out.println("ImportModelDeclaration {");

        if (!imports.isEmpty()) {
            printIndent(indent + "  ");
            System.out.print("imports=[");
            for (int i = 0; i < imports.size(); i++) {
                System.out.print(imports.get(i));
                if (i < imports.size() - 1) System.out.print(", ");
            }
            System.out.println("]");
        }

        if (from != null) {
            printIndent(indent + "  ");
            System.out.println("from='" + from + "'");
        }

        printIndent(indent);
        System.out.println("}");
    }
}
