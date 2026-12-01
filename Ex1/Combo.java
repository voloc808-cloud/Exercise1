package Ex1;

import java.util.ArrayList;
import java.util.List;

/** Composite (Composite): gói Combo, có thể chứa sản phẩm lẻ hoặc Combo khác. */
public class Combo implements Product {
    private final String name;
    private final List<Product> products = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(Product product) {
        products.add(product);
    }

    public void remove(Product product) {
        products.remove(product);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    @Override
    public String getDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Combo %s - %,.0f VND [", name, getPrice()));
        for (int i = 0; i < products.size(); i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(products.get(i).getDetails());
        }
        return sb.append("]").toString();
    }
}