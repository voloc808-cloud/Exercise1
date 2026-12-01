package Ex1;

/** ConcreteStrategy: giảm trực tiếp số tiền cố định (không để âm). */
public class FixedDiscount implements DiscountStrategy {
    private final double amount;

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculate(double total) {
        return Math.max(0, total - amount);
    }
}