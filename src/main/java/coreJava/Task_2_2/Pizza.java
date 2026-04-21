package coreJava.Task_2_2;


public abstract class Pizza {

    protected String size;
    protected String base;

    public Pizza(String size, String base) {
        this.size = size;
        this.base = base;
    }

    public abstract String getDescription();
    public abstract double getCost();
}