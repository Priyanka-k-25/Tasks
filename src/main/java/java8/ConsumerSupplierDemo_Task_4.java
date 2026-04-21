package java8;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* ===================== Product1 CLASS ===================== */

class Product1 {

    private String name;
    private double price;
    private String category;
    private String grade;

    public Product1(String name, double price, String category, String grade) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.grade = grade;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }

    @Override
    public String toString() {
        return name + " | " + price + " | " + category + " | " + grade;
    }
}

/* ===================== MAIN CLASS ===================== */

public class ConsumerSupplierDemo_Task_4 {

    /* ========== Consumer 1 ==========
       Print product either to console or file */
    public static Consumer<Product1> printProduct(String medium) {
        return product -> {
            if (medium.equalsIgnoreCase("file")) {
                try (FileWriter fw = new FileWriter("products.txt", true)) {
                    fw.write(product.toString() + "\n");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println(product);
            }
        };
    }

    /* ========== Consumer 2 ==========
       Update grade to Premium if price > 1000 */
    static Consumer<Product1> updateGradeToPremium =
            product -> {
                if (product.getPrice() > 1000) {
                    product.setGrade("Premium");
                }
            };

    /* ========== Consumer 3 ==========
       Suffix name with * if price > 3000 */
    static Consumer<Product1> suffixNameWithStar =
            product -> {
                if (product.getPrice() > 3000 && !product.getName().endsWith("*")) {
                    product.setName(product.getName() + "*");
                }
            };

    /* ========== Supplier 1 ==========
       Produce random product */
    static Supplier<Product1> randomProductSupplier = () -> {
        String[] names = {"Laptop", "Mobile", "TV", "Chair", "Watch"};
        String[] categories = {"Electronics", "Furniture"};
        Random r = new Random();

        return new Product1(
                names[r.nextInt(names.length)],
                r.nextInt(5000) + 500,
                categories[r.nextInt(categories.length)],
                "Standard"
        );
    };

    /* ========== Supplier 2 ==========
       Produce random OTP */
    static Supplier<String> otpSupplier = () -> {
        Random r = new Random();
        return String.valueOf(100000 + r.nextInt(900000));
    };

    /* ===================== MAIN METHOD ===================== */

    public static void main(String[] args) {

        List<Product1> products = new ArrayList<>();

        products.add(new Product1("Laptop", 75000, "Electronics", "Standard"));
        products.add(new Product1("Mobile", 45000, "Electronics", "Standard"));
        products.add(new Product1("Chair", 1200, "Furniture", "Standard"));
        products.add(new Product1("Table", 800, "Furniture", "Standard"));
        products.add(new Product1("Headphones", 1500, "Electronics", "Standard"));

        System.out.println("---- Update Grade to Premium ----");
        products.forEach(updateGradeToPremium);
        products.forEach(System.out::println);

        System.out.println("\n---- Suffix Name with * ----");
        products.forEach(suffixNameWithStar);
        products.forEach(System.out::println);

        System.out.println("\n---- Premium Products with * ----");
        products.stream()
                .filter(p -> p.getGrade().equalsIgnoreCase("Premium")
                          && p.getName().contains("*"))
                .forEach(System.out::println);

        System.out.println("\n---- Print to Console ----");
        products.forEach(printProduct("console"));

        System.out.println("\n---- Print to File ----");
        products.forEach(printProduct("file"));

        System.out.println("\n---- Random Product (Supplier) ----");
        System.out.println(randomProductSupplier.get());

        System.out.println("\n---- Random OTP (Supplier) ----");
        System.out.println(otpSupplier.get());
    }
}
