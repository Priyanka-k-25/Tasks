package java8.Task_8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
}

public class EmployeeStreamExample {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 28, "IT", 70000));
        employees.add(new Employee("Bob", 35, "HR", 50000));
        employees.add(new Employee("Carol", 30, "IT", 90000));

        List<String> itEmployeeNames = employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println("IT Employees by Salary: " + itEmployeeNames);
    }
}