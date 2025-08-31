package AST;

import java.util.ArrayList;
import java.util.List;

public class ThisStatement extends Statement {
    private final List<Expression> accessedExpressions = new ArrayList<>();
    private Expression assignedExpression; // ممكن يكون null

    public List<Expression> getAccessedExpressions() {
        return accessedExpressions;
    }

    public void addAccessedExpression(Expression expr) {
        this.accessedExpressions.add(expr);
    }

    public Expression getAssignedExpression() {
        return assignedExpression;
    }

    public void setAssignedExpression(Expression assignedExpression) {
        this.assignedExpression = assignedExpression;
    }

    @Override
    public void print(String indent) {
        // إذا ما في accessedExpressions ولا assignedExpression → ما يطبع شيء
        if (accessedExpressions.isEmpty() && assignedExpression == null) {
            return;
        }

        printIndent(indent);
        System.out.println("ThisStatement");

        // طباعة الـ expressions اللي بعد this
        for (Expression expr : accessedExpressions) {
            if (expr != null) {
                expr.print(indent + "  ");
            }
        }

        // طباعة قيمة الإسناد إن وجدت
        if (assignedExpression != null) {
            printIndent(indent + "  ");
            System.out.println("AssignedExpression:");
            assignedExpression.print(indent + "    ");
        }
    }

}
