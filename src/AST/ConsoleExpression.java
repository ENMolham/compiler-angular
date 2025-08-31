package AST;

public class ConsoleExpression extends Expression {
    private ConsolDeclaration console;

    public ConsoleExpression(ConsolDeclaration console) {
        this.console = console;
    }

    @Override
    public void print(String indent) {
        // إذا كانت الخاصية null، لا نطبع شيئًا
        if (console == null) return;

        printIndent(indent);
        System.out.println("ConsoleExpression:");
        console.print(indent + "  ");
    }
}
