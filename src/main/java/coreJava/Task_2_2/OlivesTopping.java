package coreJava.Task_2_2;

public class OlivesTopping extends PizzaDecorator {

    public OlivesTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Olives";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 30;
    }
}
