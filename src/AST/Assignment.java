package AST;

import java.util.ArrayList;
import java.util.List;

public class Assignment extends Statement {
    private List<String> targets = new ArrayList<>(); // قائمة الـ identifiers
    private Expression expression;                    // للـ assignmentExpressionLabel
    private List<Any_type> anyTypes = new ArrayList<>(); // للـ assignmentAnyTypeLabel

    public List<String> getTargets() {
        return targets;
    }

    public void addTarget(String target) {
        this.targets.add(target);
    }

    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    public List<Any_type> getAnyTypes() {
        return anyTypes;
    }

    public void setAnyTypes(List<Any_type> anyTypes) {
        this.anyTypes = anyTypes;
    }

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("Assignment:");
        if (!targets.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("Targets: " + String.join(", ", targets));
        }
        if (expression != null) {
            printIndent(indent + "  ");
            System.out.println("Expression:");
            expression.print(indent + "    ");
        }
        if (anyTypes != null && !anyTypes.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("AnyTypes:");
            for (Any_type any : anyTypes) {
                if (any != null) {
                    any.print(indent + "    ");
                }
            }
        }
    }

}
