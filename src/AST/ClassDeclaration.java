package AST;

import java.util.ArrayList;
import java.util.List;

public class ClassDeclaration extends Statement {
    private String className;
    private String extendsClassName; // قد تكون null
    private List<String> implementsList = new ArrayList<>();
    private List<ClassBody> classBodies = new ArrayList<>();

    public String getClassName() {
        return className;
    }
    public void setClassName(String className) {
        this.className = className;
    }

    public String getExtendsClassName() {
        return extendsClassName;
    }
    public void setExtendsClassName(String extendsClassName) {
        this.extendsClassName = extendsClassName;
    }

    public List<String> getImplementsList() {
        return implementsList;
    }
    public void addImplement(String implementName) {
        this.implementsList.add(implementName);
    }

    public List<ClassBody> getClassBodies() {
        return classBodies;
    }
    public void addClassBody(ClassBody body) {
        this.classBodies.add(body);
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت كل الخصائص null والقوائم فارغة، لا نطبع شيء
        boolean hasImplements = implementsList.stream().anyMatch(impl -> impl != null && !impl.isEmpty());
        boolean hasBodies = classBodies.stream().anyMatch(body -> body != null);
        if (className == null && extendsClassName == null && !hasImplements && !hasBodies) return;

        printIndent(indent);
        System.out.println("ClassDeclaration {");

        String childIndent = indent + "    ";

        if (className != null) {
            printIndent(childIndent);
            System.out.println("className: " + className);
        }

        if (extendsClassName != null) {
            printIndent(childIndent);
            System.out.println("extendsClassName: " + extendsClassName);
        }

        if (hasImplements) {
            printIndent(childIndent);
            System.out.println("implementsList:");
            for (String impl : implementsList) {
                if (impl != null && !impl.isEmpty()) {
                    printIndent(childIndent + "    ");
                    System.out.println("- " + impl);
                }
            }
        }

        if (hasBodies) {
            printIndent(childIndent);
            System.out.println("classBodies:");
            for (ClassBody body : classBodies) {
                if (body != null) {
                    body.print(childIndent + "    ");
                }
            }
        }

        printIndent(indent);
        System.out.println("}");
    }
}
