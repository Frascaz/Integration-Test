package gemini;

public class BankService {
    static double balance;

    public BankService(double initialBalance) {
        this.balance = initialBalance;
    }

    public static void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds");
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}