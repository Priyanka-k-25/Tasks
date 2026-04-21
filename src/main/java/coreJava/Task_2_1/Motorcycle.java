package coreJava.Task_2_1;

public class Motorcycle implements Vehicle {

    @Override
    public void start() {
        System.out.println("Motorcycle started");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle stopped");
    }

    @Override
    public void service() {
        System.out.println("Motorcycle servicing completed");
    }
}