package id.ac.polinema;

public abstract class Account {
    private String accountNumber;
    private Customer customer;
    protected double balance;

    public Account(String accountNumber, Customer customer, double balance) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    protected abstract boolean canWithdraw(double amount);

    public abstract double monthlyFee();

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (!canWithdraw(amount)) {
            throw new InsufficientBalanceException(
                    accountNumber + ": insufficient balance for a withdrawal of " + amount);
        }
        balance -= amount;
    }

    public void printInfo() {
        System.out.println(accountNumber + " | " + customer.getName() + " | balance: " + balance);
    }
}
