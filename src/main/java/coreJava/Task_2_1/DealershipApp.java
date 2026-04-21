package coreJava.Task_2_1;

public class DealershipApp {
    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle truck = new Truck();


        car.start();
        truck.start();
     
        car.service();
        truck.service();
     
    }
}