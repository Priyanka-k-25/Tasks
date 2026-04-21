package designPatterns.Task4;

public class ChatWidget extends PageDecorator {

    public ChatWidget(Page page) {
        super(page);
    }

    @Override
    public int getRank() {
        return super.getRank() + 7;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Chat";
    }
}
