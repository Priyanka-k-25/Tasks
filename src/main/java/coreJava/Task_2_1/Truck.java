package coreJava.Task_2_1;

public class Truck implements Vehicle {

    @Override
    public void start() {
        System.out.println("Truck started");
    }

    @Override
    public void stop() {
        System.out.println("Truck stopped");
    }

    @Override
    public void service() {
        System.out.println("Truck servicing with heavy equipment check");
    }
}
