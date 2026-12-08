public class PricingEngine {
    public double finalPrice(double price, double discountPercent) {
        if (price < 0 || discountPercent < 0 || discountPercent > 100) throw new IllegalArgumentException();
        return price * (1 - discountPercent / 100.0);
    }
}
