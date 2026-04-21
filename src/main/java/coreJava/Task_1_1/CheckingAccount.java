package coreJava.Task_1_1;

public class CheckingAccount extends Account {

    private int transactionLimit;
    private int transactionsDone = 0;

    public CheckingAccount(String accountNumber, double balance, int transactionLimit) {
        super(accountNumber, balance);
        this.transactionLimit = transactionLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (transactionsDone >= transactionLimit) {
            System.out.println("Transaction limit exceeded!");
            return;
        }

        if (amount <= balance) {
            balance -= amount;
            transactionsDone++;
            System.out.println("Withdrawn from checking: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}