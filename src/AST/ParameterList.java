package AST;

import java.util.ArrayList;
import java.util.List;

public class ParameterList extends ASTNode {
    private final List<Expression> parameters = new ArrayList<>();

    public void addParameter(Expression parameter) {
        if (parameter != null) {
            this.parameters.add(parameter);
        }
    }

    @Override
    public void print(String indent) {
        // إذا كانت القائمة فارغة فلا نطبع شيء
        if (parameters.isEmpty()) {
            return;
        }

        printIndent(indent);
        System.out.println("ParameterList:");

        for (Expression param : parameters) {
            if (param != null) {
                param.print(indent + "  ");
            }
        }
    }
}
