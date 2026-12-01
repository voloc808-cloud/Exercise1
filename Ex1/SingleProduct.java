package Ex1;

/** Leaf (Composite): sản phẩm đơn lẻ. */
public class SingleProduct implements Product {
    private final String name;
    private final double price;

    public SingleProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDetails() {
        return String.format("%s - %,.0f VND", name, price);
    }
}