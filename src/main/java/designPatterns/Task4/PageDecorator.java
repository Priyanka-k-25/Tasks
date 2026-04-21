package designPatterns.Task4;

public abstract class PageDecorator implements Page {

    protected Page page;

    public PageDecorator(Page page) {
        this.page = page;
    }

    @Override
    public int getRank() {
        return page.getRank();
    }

    @Override
    public String getDescription() {
        return page.getDescription();
    }
}