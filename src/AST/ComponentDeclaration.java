package AST;

import java.util.ArrayList;
import java.util.List;

public class ComponentDeclaration extends Declaration {
    private List<ComponentBody> componentBodyArrayList = new ArrayList<>();

    public void setComponentBodyArrayList(List<ComponentBody> componentBodyArrayList) {
        this.componentBodyArrayList = componentBodyArrayList;
    }

    @Override
    public void print(String indent) {
        // تحقق أولاً: إذا كانت القائمة فارغة أو كل العناصر null، لا نطبع شيئًا
        boolean hasBodies = componentBodyArrayList.stream().anyMatch(body -> body != null);
        if (!hasBodies) return;

        printIndent(indent);
        System.out.println("ComponentDeclaration {");
        for (ComponentBody body : componentBodyArrayList) {
            if (body != null) {
                body.print(indent + "  ");
            }
        }
        printIndent(indent);
        System.out.println("}");
    }
}
