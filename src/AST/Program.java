package AST;

import java.util.ArrayList;
import java.util.List;

public class Program extends ASTNode {
    private List<Statement> statementArrayList = new ArrayList<>();

    public void setStatementArrayList(List<Statement> statementArrayList) {
        this.statementArrayList = statementArrayList;
    }

    public void addStatement(Statement stmt) {
        if (stmt != null) this.statementArrayList.add(stmt);
    }

    public List<Statement> getStatementArrayList() {
        return statementArrayList;
    }

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("Program {");

        String childIndent = indent + "  ";
        if (statementArrayList.isEmpty()) {
            printIndent(childIndent);
            System.out.println("(empty)");
        } else {
            for (Statement stmt : statementArrayList) {
                if (stmt != null) {
                    stmt.print(childIndent);
                } else {
                    printIndent(childIndent);
                    System.out.println("null");
                }
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
