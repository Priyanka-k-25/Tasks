package designPatterns.Task4;

public class MobilePage implements Page {

    @Override
    public int getRank() {
        return 10; // base rank for mobile
    }

    @Override
    public String getDescription() {
        return "Mobile Page";
    }
}