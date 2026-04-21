package designPatterns.Task4;

public class WebPageApplication {

    public static void main(String[] args) {

        // Base page format
        Page page = new MobilePage();

        // Add widgets dynamically
        page = new HeaderWidget(page);
        page = new ChatWidget(page);
        page = new FooterWidget(page);

        System.out.println("Page Description: " + page.getDescription());
        System.out.println("Final Page Rank: " + page.getRank());
    }
}