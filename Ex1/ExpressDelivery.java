package Ex1;

/** ConcreteDecorator (Decorator): Giao hang hoa toc (+30000 VND). */
public class ExpressDelivery extends OrderDecorator {
    private static final double FEE = 30000;

    public ExpressDelivery(Order order) {
        super(order);
    }

    @Override
    public double getTotal() {
        return super.getTotal() + FEE;
    }
}