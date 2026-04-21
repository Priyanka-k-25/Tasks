package java8.Task_7;

@FunctionalInterface
interface EmployeeFactory {
    Employee create(String name, long account, double salary);
}
