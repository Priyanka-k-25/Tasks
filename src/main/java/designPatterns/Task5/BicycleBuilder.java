package designPatterns.Task5;

public class BicycleBuilder {

    boolean gears;
    boolean doubleStand;
    boolean doubleSeat;
    boolean carrier;

    public BicycleBuilder withGears() {
        this.gears = true;
        return this;
    }

    public BicycleBuilder withDoubleStand() {
        this.doubleStand = true;
        return this;
    }

    public BicycleBuilder withDoubleSeat() {
        this.doubleSeat = true;
        return this;
    }

    public BicycleBuilder withCarrier() {
        this.carrier = true;
        return this;
    }

    public Bicycle build() {
        return new Bicycle(this);
    }
}