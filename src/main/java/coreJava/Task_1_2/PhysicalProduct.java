package coreJava.Task_1_2;

public class PhysicalProduct extends Product {

    private double shippingCost;

    public PhysicalProduct(String productId, double price, int quantityOnHand, double shippingCost) {
        super(productId, price, quantityOnHand);
        this.shippingCost = shippingCost;
    }

    @Override
    public double getPrice() {
        return price + shippingCost;
    }
}