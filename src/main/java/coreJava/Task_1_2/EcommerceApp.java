package coreJava.Task_1_2;

public class EcommerceApp {
    public static void main(String[] args) {

        Product laptop = new PhysicalProduct("P101", 50000, 10, 500);
        Product ebook = new DigitalProduct("D201", 500, 100);

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(laptop);
        cart.addProduct(ebook);

        System.out.println("Total bill: " + cart.calculateTotal());
    }
}