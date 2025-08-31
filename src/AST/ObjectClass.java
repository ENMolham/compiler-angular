package AST;

import java.util.List;

public class ObjectClass extends Statement {
    private String variableName;
    private String className;
    private List<Expression> expressions;

    public String getVariableName() {
        return variableName;
    }
    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    public String getClassName() {
        return className;
    }
    public void setClassName(String className) {
        this.className = className;
    }

    public List<Expression> getExpressions() {
        return expressions;
    }
    public void setExpressions(List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت كل الخصائص فارغة، لا نطبع شيئًا
        boolean expressionsEmpty = (expressions == null || expressions.isEmpty());
        if (variableName == null && className == null && expressionsEmpty) return;

        printIndent(indent);
        System.out.println("ObjectClass {");

        String childIndent = indent + "    ";

        if (variableName != null) {
            printIndent(childIndent);
            System.out.println("variableName: " + variableName);
        }

        if (className != null) {
            printIndent(childIndent);
            System.out.println("className: " + className);
        }

        if (!expressionsEmpty) {
            printIndent(childIndent);
            System.out.println("expressions:");
            for (Expression expr : expressions) {
                if (expr != null) {
                    expr.print(childIndent + "    ");
                }
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
