package Ex1;

public class Main {
    public static void main(String[] args) {
        // 1. San pham le va Combo
        Product book = new SingleProduct("Sach Design Patterns", 300_000);
        Product pen = new SingleProduct("But ky", 50_000);
        Combo studentCombo = new Combo("Sinh Vien");
        studentCombo.add(new SingleProduct("Tai nghe", 400_000));
        studentCombo.add(new SingleProduct("Chuot", 200_000));

        // 2. Gio hang + Iterator
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(book);
        cart.addProduct(pen);
        cart.addProduct(studentCombo);

        System.out.println("=== HOA DON ===");
        Iterator it = cart.createIterator();
        double rawTotal = 0;
        while (it.hasNext()) {
            Product p = it.next();
            System.out.println("- " + p.getDetails());
            rawTotal += p.getPrice();
        }
        System.out.printf("Tong tien goc: %,.0f VND%n", rawTotal);

        // 3. Decorator: goi qua + giao hoa toc
        Order order = new ExpressDelivery(new GiftWrap(new BasicOrder(cart)));
        double total = order.getTotal();
        System.out.printf("Tong don hang (Goi qua + Giao hoa toc): %,.0f VND%n", total);

        // 4. Strategy: doi chinh sach giam gia luc runtime
        Checkout checkout = new Checkout(new PercentageDiscount(10));
        System.out.printf("Giam 10%% -> thanh toan: %,.0f VND%n", checkout.calculatePayment(total));

        checkout.setStrategy(new FixedDiscount(150_000));
        System.out.printf("Giam 150.000 -> thanh toan: %,.0f VND%n", checkout.calculatePayment(total));
    }
}