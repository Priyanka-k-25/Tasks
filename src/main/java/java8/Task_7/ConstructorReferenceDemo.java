package java8.Task_7;

public class ConstructorReferenceDemo {

    public static void main(String[] args) {

        // Constructor reference
        EmployeeFactory factory = Employee::new;

        // Creating Employee object
        Employee emp = factory.create("Priyanka", 1234567890L, 75000);

        // Display employee details
        emp.displayDetails();
    }
}
