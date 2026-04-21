package java8.Task_8;

import java.util.*;
import java.util.stream.Collectors;

class Transaction {
    private double amount;
    private String currency;
    private String status;

    public Transaction(double amount, String currency, String status) {
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getStatus() { return status; }
}

public class TransactionStreamExample {
    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
                new Transaction(100, "USD", "COMPLETED"),
                new Transaction(200, "USD", "PENDING"),
                new Transaction(150, "INR", "COMPLETED"),
                new Transaction(300, "INR", "COMPLETED")
        );

        Map<String, Double> totals = transactions.stream()
                .filter(t -> t.getStatus().equals("COMPLETED"))
                .collect(Collectors.groupingBy(
                        Transaction::getCurrency,
                        Collectors.summingDouble(Transaction::getAmount)));

        System.out.println("Total Amount by Currency: " + totals);
    }
}