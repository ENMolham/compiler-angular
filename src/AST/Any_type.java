package AST;

import java.util.ArrayList;
import java.util.List;

public class Any_type extends ASTNode {
    private List<Product> productArrayList = new ArrayList<>();
    private String rawValue;

    public List<Product> getProductArrayList() {
        return productArrayList;
    }

    public void setProductArrayList(List<Product> productArrayList) {
        this.productArrayList = productArrayList;
    }

    public String getRawValue() {
        return rawValue;
    }

    public void setRawValue(String rawValue) {
        this.rawValue = rawValue;
    }

    @Override
    public void print(String indent) {
        printIndent(indent);
        System.out.println("Any_type:");
        if (rawValue != null) {
            printIndent(indent + "  ");
            System.out.println("RawValue: " + rawValue);
        }
        if (productArrayList != null && !productArrayList.isEmpty()) {
            printIndent(indent + "  ");
            System.out.println("ProductArrayList:");
            for (Product product : productArrayList) {
                if (product != null) {
                    product.print(indent + "    ");
                }
            }
        }
    }

}
