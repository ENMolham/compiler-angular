package AST;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Block extends ASTNode {
    private final List<Statement> statementArrayList = new ArrayList<>();

    public List<Statement> getStatementArrayList() {
        return statementArrayList;
    }

    @Override
    public void print(String indent) {
        boolean hasNonNull = statementArrayList.stream().anyMatch(Objects::nonNull);
        if (!hasNonNull) {
            return; // لا شيء للطباعة
        }
        printIndent(indent);
        System.out.println("Block:");
        for (Statement stmt : statementArrayList) {
            if (stmt != null) {
                stmt.print(indent + "  ");
            }
        }
    }
}
