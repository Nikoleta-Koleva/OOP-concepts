package encapsulation;

public class BankAccount {
    // 1. Private attributes
    private String owner;
    private double balance;

    // 2. Getters and setters
    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // 3. Deposit method
    public void deposit(double amount) {
        // Only positive amounts can be deposited.
        // Add the amount to the current balance.
        if (amount > 0) {
            balance += amount;
        }
    }

    // 4. Withdraw method
    public void withdraw(double amount) {
        // Only positive amounts can be withdrawn.
        // The withdrawal cannot exceed the current balance.
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    // 5. Display account information
    public void displayAccountInfo() {
        System.out.println("Account Owner: " + owner);
        System.out.println("Account Balance: $" + balance);
    }

}
