package designPatterns.Task5;

public final class Bicycle {

    private final boolean gears;
    private final boolean doubleStand;
    private final boolean doubleSeat;
    private final boolean carrier;

    Bicycle(BicycleBuilder builder) {
        this.gears = builder.gears;
        this.doubleStand = builder.doubleStand;
        this.doubleSeat = builder.doubleSeat;
        this.carrier = builder.carrier;
    }

    @Override
    public String toString() {
        return "Bicycle Configuration {" +
                "gears=" + gears +
                ", doubleStand=" + doubleStand +
                ", doubleSeat=" + doubleSeat +
                ", carrier=" + carrier +
                '}';
    }

    // ✅ NO setters → object is immutable
}
