package Ex1;

/** ConcreteDecorator (Decorator): Bao hiem roi vo (+50000 VND). */
public class Insurance extends OrderDecorator {
    private static final double FEE = 50000;

    public Insurance(Order order) {
        super(order);
    }

    @Override
    public double getTotal() {
        return super.getTotal() + FEE;
    }
}