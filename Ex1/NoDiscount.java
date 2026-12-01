package Ex1;

/** ConcreteStrategy: không giảm giá. */
public class NoDiscount implements DiscountStrategy {
    @Override
    public double calculate(double total) {
        return total;
    }
}