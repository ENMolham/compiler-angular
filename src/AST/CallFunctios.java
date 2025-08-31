package AST;

import java.util.ArrayList;
import java.util.List;

public class CallFunctios extends Statement {
    private String functionName;
    private final List<Expression> arguments = new ArrayList<>();

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public void addArgument(Expression expr) {
        this.arguments.add(expr);
    }

    @Override
    public void print(String indent) {
        // تحقق أولًا: إذا كانت كل الخصائص فارغة أو null، لا نطبع شيء
        boolean hasArguments = arguments.stream().anyMatch(arg -> arg != null);
        if (functionName == null && !hasArguments) return;

        printIndent(indent);
        System.out.println("CallFunctios:");

        if (functionName != null) {
            printIndent(indent + "  ");
            System.out.println("functionName: " + functionName);
        }

        if (hasArguments) {
            printIndent(indent + "  ");
            System.out.println("arguments:");
            for (Expression arg : arguments) {
                if (arg != null) {
                    arg.print(indent + "    ");
                }
            }
        }
    }
}
