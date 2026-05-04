package lab2.problem3.model;

public class Account {
    protected double balance;
    private int accNumber;
    public Account(int acc) {
        balance = 0.0;
        accNumber = acc;
    }

    public void deposit(double sum) {
        balance += sum;
    }

    public void withdraw(double sum) {
        balance -= sum;
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accNumber;
    }

    public void transfer(double amount, Account other) {
        this.withdraw(amount);
        other.deposit(amount);
    }

    @Override
    public String toString() {
        return "Account number: " + accNumber + ", Balance: " + balance;
    }

    public final void print() {
        System.out.println(toString());
    }
}