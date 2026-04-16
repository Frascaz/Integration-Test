package gemini;

public class DiscountCalculator {
    public static double applyDiscount(double price, int age) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        if (age < 18 || age > 65) {
            return price * 0.8; // 20% di sconto
        }
        return price;
    }
}