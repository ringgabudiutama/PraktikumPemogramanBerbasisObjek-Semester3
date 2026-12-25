package id.ac.polinema;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MINIMUM_BALANCE = 50000;
    private double interestRate;

    public SavingsAccount(String accountNumber, Customer customer, double balance, double interestRate) {
        super(accountNumber, customer, balance);
        this.interestRate = interestRate;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && balance - amount >= MINIMUM_BALANCE;
    }

    @Override
    public double monthlyFee() {
        return 0.0;
    }

    @Override
    public void applyInterest() {
        deposit(balance * interestRate);
    }
}
