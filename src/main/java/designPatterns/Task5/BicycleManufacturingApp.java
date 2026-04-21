package designPatterns.Task5;

public class BicycleManufacturingApp {

    public static void main(String[] args) {

        Bicycle bicycle = new BicycleBuilder()
                .withGears()
                .withDoubleStand()
                .withCarrier()
                .build();

        System.out.println(bicycle);
    }
}