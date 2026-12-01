package Ex1;

import java.util.ArrayList;
import java.util.List;

/** Aggregate (Iterator): giỏ hàng, không lộ cấu trúc lưu trữ bên trong. */
public class ShoppingCart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public CartIterator createIterator() {
        return new CartIterator(products.iterator());
    }
}