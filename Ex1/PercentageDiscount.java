package Ex1;

/** ConcreteStrategy: giảm theo phần trăm. */
public class PercentageDiscount implements DiscountStrategy {
    private final double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double calculate(double total) {
        return total - total * percent / 100.0;
    }
}