package Ex1;

/** ConcreteComponent (Decorator): đơn hàng cơ bản, tổng = tổng giá trị giỏ hàng. */
public class BasicOrder implements Order {
    private final ShoppingCart cart;

    public BasicOrder(ShoppingCart cart) {
        this.cart = cart;
    }

    @Override
    public double getTotal() {
        double total = 0;
        Iterator it = cart.createIterator();
        while (it.hasNext()) {
            total += it.next().getPrice();
        }
        return total;
    }
}