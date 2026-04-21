package designPatterns.Task4;

public class HeaderWidget extends PageDecorator {

    public HeaderWidget(Page page) {
        super(page);
    }

    @Override
    public int getRank() {
        return super.getRank() + 5;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Header";
    }
}