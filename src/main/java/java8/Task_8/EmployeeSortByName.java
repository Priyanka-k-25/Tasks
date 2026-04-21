package java8.Task_8;

import java.util.*;
import java.util.stream.Collectors;

class Employee1 {
    String name;

    Employee1(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

public class EmployeeSortByName {
    public static void main(String[] args) {

        List<Employee1> employees = Arrays.asList(
                new Employee1("Charlie"),
                new Employee1("Alice"),
                new Employee1("Bob")
        );

        List<Employee1> sortedList = employees.stream()
                .sorted(Comparator.comparing(Employee1::getName))
                .collect(Collectors.toList());

        sortedList.forEach(e -> System.out.println(e.getName()));
    }
}