package AST;

public class ServiceDeclaration extends Declaration {
    private String providedIn;

    public void setProvidedIn(String providedIn) {
        this.providedIn = providedIn;
    }
    @Override
    public void print(String indent) {
        if (providedIn == null) {
            return; // لا يطبع أي شيء إذا لم يكن هناك providedIn
        }

        printIndent(indent);
        System.out.println("ServiceDeclaration {");

        printIndent(indent + "  ");
        System.out.println("providedIn: " + providedIn);

        printIndent(indent);
        System.out.println("}");
    }


}
