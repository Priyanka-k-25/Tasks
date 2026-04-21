package coreJava.Task_1_2;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added: " + product.productId);
    }

    public void removeProduct(Product product) {
        products.remove(product);
        System.out.println("Product removed: " + product.productId);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice(); 
        }
        return total;
    }
}