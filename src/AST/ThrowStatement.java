package AST;

public class ThrowStatement extends Statement {
    private String exceptionName;
    private String message;

    public void setExceptionName(String exceptionName) {
        this.exceptionName = exceptionName;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public void print(String indent) {
        // إذا ما في ولا معلومة → ما يطبع شيء
        if (exceptionName == null && message == null) {
            return;
        }

        printIndent(indent);
        System.out.println("ThrowStatement {");

        if (exceptionName != null) {
            printIndent(indent + "  ");
            System.out.println("exceptionName = " + exceptionName);
        }

        if (message != null) {
            printIndent(indent + "  ");
            System.out.println("message = " + message);
        }

        printIndent(indent);
        System.out.println("}");
    }

}
