package Ex1;

/** Decorator (Decorator): lớp trừu tượng bọc một Order. */
public abstract class OrderDecorator implements Order {
    protected final Order order;

    protected OrderDecorator(Order order) {
        this.order = order;
    }

    @Override
    public double getTotal() {
        return order.getTotal();
    }
}
