package AST;

import java.util.ArrayList;
import java.util.List;

public class IfStatement extends Statement {
    private final List<Expression> conditions = new ArrayList<>();
    private final List<Statement> ifStatements = new ArrayList<>();
    private final List<Statement> elseStatements = new ArrayList<>();

    // شروط الـ if
    public List<Expression> getConditions() {
        return conditions;
    }

    public void addCondition(Expression expr) {
        if (expr != null) this.conditions.add(expr);
    }

    // جسم الـ if
    public List<Statement> getIfStatements() {
        return ifStatements;
    }

    public void addIfStatement(Statement stmt) {
        if (stmt != null) this.ifStatements.add(stmt);
    }

    // جسم الـ else
    public List<Statement> getElseStatements() {
        return elseStatements;
    }

    public void addElseStatement(Statement stmt) {
        if (stmt != null) this.elseStatements.add(stmt);
    }

    @Override
    public void print(String indent) {
        // تحقق أولي: إذا كانت كل القوائم فارغة، لا نطبع شيئًا
        if (conditions.isEmpty() && ifStatements.isEmpty() && elseStatements.isEmpty()) return;

        printIndent(indent);
        System.out.println("IfStatement:");

        // طباعة الشروط
        if (!conditions.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("Conditions:");
            for (Expression expr : conditions) {
                if (expr != null) expr.print(indent + "    ");
            }
        }

        // طباعة جسم الـ if
        if (!ifStatements.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("IfBlock:");
            for (Statement stmt : ifStatements) {
                if (stmt != null) stmt.print(indent + "    ");
            }
        }

        // طباعة جسم الـ else
        if (!elseStatements.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("ElseBlock:");
            for (Statement stmt : elseStatements) {
                if (stmt != null) stmt.print(indent + "    ");
            }
        }
    }
}
