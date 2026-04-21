package coreJava.Task_1_1;

public abstract class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public abstract void withdraw(double amount);

    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }
}