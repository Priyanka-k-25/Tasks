package coreJava.Task_1_1;

public class BankApp {
    public static void main(String[] args) {

        Account savings = new SavingsAccount("SAV123", 5000, 5);
        Account checking = new CheckingAccount("CHK456", 3000, 2);

        savings.deposit(1000);
        savings.withdraw(2000);
        savings.checkBalance();

        checking.withdraw(500);
        checking.withdraw(500);
        checking.withdraw(500); // exceeds limit
    }
}