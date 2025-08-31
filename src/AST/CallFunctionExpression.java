package AST;

public class CallFunctionExpression extends Expression {
    private CallFunctios call;

    public CallFunctionExpression(CallFunctios call) {
        this.call = call;
    }

    @Override
    public void print(String indent) {
        if (call == null) return;

        printIndent(indent);
        System.out.println("CallFunction:");
        call.print(indent + "  ");
    }
}
