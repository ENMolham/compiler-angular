package AST;

import java.util.ArrayList;
import java.util.List;

public class ConsolDeclaration extends Statement {
    private String methodName; // LOG أو expression
    private final List<Expression> arguments = new ArrayList<>();

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public void addArgument(Expression expr) {
        this.arguments.add(expr);
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت كل الخصائص null والقائمة فارغة، لا نطبع شيئًا
        boolean hasArguments = arguments.stream().anyMatch(arg -> arg != null);
        if (methodName == null && !hasArguments) return;

        printIndent(indent);
        System.out.println("ConsolDeclaration:");

        if (methodName != null) {
            printIndent(indent + "  ");
            System.out.println("Method: " + methodName);
        }

        if (hasArguments) {
            printIndent(indent + "  ");
            System.out.println("Arguments:");
            for (Expression arg : arguments) {
                if (arg != null) {
                    arg.print(indent + "    ");
                }
            }
        }
    }
}
