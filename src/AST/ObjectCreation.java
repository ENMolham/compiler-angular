package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectCreation extends Statement {
    private String variableName;
    private String className;
    private final List<Expression> arguments = new ArrayList<>();

    public String getVariableName() { return variableName; }
    public void setVariableName(String variableName) { this.variableName = variableName; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public List<Expression> getArguments() { return arguments; }
    public void setArguments(List<Expression> arguments) {
        this.arguments.clear();
        if (arguments != null) this.arguments.addAll(arguments);
    }
    public void addArgument(Expression expr) {
        if (expr != null) this.arguments.add(expr);
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت كل الخصائص null والقائمة فارغة، لا نطبع شيئًا
        if (variableName == null && className == null && arguments.isEmpty()) return;

        printIndent(indent);
        System.out.println("ObjectCreation:");

        if (variableName != null) {
            printIndent(indent + "  ");
            System.out.println("VariableName: " + variableName);
        }

        if (className != null) {
            printIndent(indent + "  ");
            System.out.println("ClassName: " + className);
        }

        if (!arguments.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("Arguments:");
            for (Expression expr : arguments) {
                if (expr != null) {
                    expr.print(indent + "    ");
                }
            }
        }
    }
}
