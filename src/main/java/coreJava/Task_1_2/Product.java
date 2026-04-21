package coreJava.Task_1_2;

public abstract class Product {
    protected String productId;
    protected double price;
    protected int quantityOnHand;

    public Product(String productId, double price, int quantityOnHand) {
        this.productId = productId;
        this.price = price;
        this.quantityOnHand = quantityOnHand;
    }

    public abstract double getPrice();
}
