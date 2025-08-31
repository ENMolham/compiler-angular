package AST;

public class StringExpression extends Expression {
    private String text;

    public StringExpression(String text) {
        this.text = text;
    }

    @Override
    public void print(String indent) {
        if (text == null) {
            return; // لا يطبع أي شيء إذا لم يكن هناك نص
        }

        printIndent(indent);
        System.out.println("String: \"" + text + "\"");
    }

}
