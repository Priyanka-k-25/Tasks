package designPatterns.Task4;

public class FooterWidget extends PageDecorator {

    public FooterWidget(Page page) {
        super(page);
    }

    @Override
    public int getRank() {
        return super.getRank() + 3;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Footer";
    }
}