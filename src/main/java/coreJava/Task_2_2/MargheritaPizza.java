package coreJava.Task_2_2;

public class MargheritaPizza extends Pizza {

    public MargheritaPizza(String size, String base) {
        super(size, base);
    }

    @Override
    public String getDescription() {
        return size + " Margherita Pizza with " + base + " base";
    }

    @Override
    public double getCost() {
        return 200;
    }
}