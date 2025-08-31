package AST;

import java.util.LinkedHashMap;
import java.util.Map;

public class MapLiteral {
    private Map<String, Object> properties = new LinkedHashMap<>();

    public void setProperties(Map<String, Object> properties) {
        this.properties = properties;
    }

    public void print(String indent) {
        // تحقق أولي: إذا كانت الخريطة فارغة، لا نطبع شيئًا
        if (properties.isEmpty()) return;

        System.out.println(indent + "MapLiteral {");
        String childIndent = indent + "    ";
        for (Map.Entry<String, Object> entry : properties.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                System.out.print(childIndent + entry.getKey() + ": ");
                if (value instanceof MapLiteral) {
                    System.out.println();
                    ((MapLiteral) value).print(childIndent + "    ");
                } else {
                    System.out.println(value);
                }
            }
        }
        System.out.println(indent + "}");
    }
}
