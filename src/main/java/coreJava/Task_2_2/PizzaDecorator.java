package coreJava.Task_2_2;

public abstract class PizzaDecorator extends Pizza {

    protected Pizza pizza;

    public PizzaDecorator(Pizza pizza) {
        super(pizza.size, pizza.base);
        this.pizza = pizza;
    }
}
