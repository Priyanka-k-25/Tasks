package designPatterns.Task4;

public class DesktopPage implements Page {

    @Override
    public int getRank() {
        return 20; // base rank for desktop
    }

    @Override
    public String getDescription() {
        return "Desktop Page";
    }
}
