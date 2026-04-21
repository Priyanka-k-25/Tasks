package java8;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Product {

    private String name;
    private double price;
    private String category;
    private String grade;

    public Product(String name, double price, String category, String grade) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " | " + price + " | " + category + " | " + grade;
    }
}

public class ProductApplication_Task_3 {

    // 1. Cost of all products
    public static double totalCost(List<Product> products) {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // 2. Cost of products with price > 1000
    public static double costOfProductsAbove1000(List<Product> products) {
        return products.stream()
                .filter(p -> p.getPrice() > 1000)
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // 3. Cost of electronic products
    public static double costOfElectronicProducts(List<Product> products) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("Electronics"))
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // 4. Products with price > 1000 and category Electronics
    public static List<Product> expensiveElectronicProducts(List<Product> products) {
        return products.stream()
                .filter(p -> p.getPrice() > 1000 &&
                             p.getCategory().equalsIgnoreCase("Electronics"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 75000, "Electronics", "A"));
        products.add(new Product("Mobile", 45000, "Electronics", "A"));
        products.add(new Product("Chair", 1200, "Furniture", "B"));
        products.add(new Product("Table", 800, "Furniture", "B"));
        products.add(new Product("Headphones", 1500, "Electronics", "A"));

        System.out.println("Total cost of all products:");
        System.out.println(totalCost(products));

        System.out.println("\nCost of products with price > 1000:");
        System.out.println(costOfProductsAbove1000(products));

        System.out.println("\nCost of electronic products:");
        System.out.println(costOfElectronicProducts(products));

        System.out.println("\nProducts with price > 1000 and Electronics category:");
        List<Product> result = expensiveElectronicProducts(products);
        result.forEach(System.out::println);
    }
}
