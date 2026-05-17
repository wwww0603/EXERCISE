package exceptionsdemo;

public class Budget {

    private double balance;

    public Budget(double balance) {

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance must not be negative.");
        }

        this.balance = balance;
    }

    public void spend(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Spend amount must be positive.");
        }

        if (balance - amount < 0) {
            throw new InsufficientBudgetException(
                    "Spending would make balance negative."
            );
        }

        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}