package coreJava.Task_1_2;

public class DigitalProduct extends Product {

    public DigitalProduct(String productId, double price, int quantityOnHand) {
        super(productId, price, quantityOnHand);
    }

    @Override
    public double getPrice() {
        return price; // no shipping cost
    }
}
