package coreJava.Task_1_1;

public class SavingsAccount extends Account {

    private double interestRate; // example: 5%

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn from savings: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}