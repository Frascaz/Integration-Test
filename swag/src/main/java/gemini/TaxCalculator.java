package gemini;

public class TaxCalculator {
    public double calculateTax(double income) {
        if (income < 0) throw new IllegalArgumentException("Income cannot be negative");
        if (income <= 20000) return income * 0.10;
        if (income <= 50000) return income * 0.20;
        return income * 0.30;
    }
}