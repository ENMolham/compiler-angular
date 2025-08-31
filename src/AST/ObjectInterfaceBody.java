package AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectInterfaceBody extends ASTNode {
    public static class Property extends ASTNode {
        private final String key;
        private final String value;

        public Property(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() { return key; }
        public String getValue() { return value; }

        @Override
        public void print(String indent) {
            System.out.println(indent + key + ": " + value);
        }
    }

    private final List<Property> properties = new ArrayList<>();

    public void addProperty(Property property) {
        if (property != null) properties.add(property);
    }

    @Override
    public void print(String indent) {
        // لا تطبع شيئًا إذا كانت القائمة فارغة
        if (properties.isEmpty()) return;

        for (Property prop : properties) {
            prop.print(indent + "  ");
        }
    }
}
