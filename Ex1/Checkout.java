package Ex1;

/** Context (Strategy): thanh toán, có thể đổi chính sách giảm giá lúc runtime. */
public class Checkout {
    private DiscountStrategy strategy;

    public Checkout(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculatePayment(double total) {
        return strategy.calculate(total);
    }
}