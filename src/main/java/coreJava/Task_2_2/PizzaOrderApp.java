package coreJava.Task_2_2;

public class PizzaOrderApp {
    public static void main(String[] args) {

        Pizza pizza = new MargheritaPizza("Medium", "Thin");

        pizza = new CheeseTopping(pizza);
        pizza = new OlivesTopping(pizza);

        System.out.println(pizza.getDescription());
        System.out.println("Total Cost: " + pizza.getCost());
    }
}

