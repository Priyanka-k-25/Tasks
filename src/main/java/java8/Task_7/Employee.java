package java8.Task_7;

class Employee {

    private String name;
    private long account;
    private double salary;

    public Employee(String name, long account, double salary) {
        this.name = name;
        this.account = account;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee Name   : " + name);
        System.out.println("Account Number  : " + account);
        System.out.println("Salary          : " + salary);
    }
}
