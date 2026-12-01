package Ex1;

/** ConcreteDecorator (Decorator): Goi qua tang (+20000 VND). */
public class GiftWrap extends OrderDecorator {
    private static final double FEE = 20000;

    public GiftWrap(Order order) {
        super(order);
    }

    @Override
    public double getTotal() {
        return super.getTotal() + FEE;
    }
}