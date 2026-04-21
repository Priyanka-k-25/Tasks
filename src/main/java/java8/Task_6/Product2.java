package java8.Task_6;

class Product2 {

    private String name;
    private double price;
    private String category;
    private String grade;

    public Product2(String name, double price, String category, String grade) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.grade = grade;
    }

    // Getters (added for completeness / future use)
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getGrade() { return grade; }
}