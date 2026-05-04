package testNG.Task_3;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablePage;

public class WebTableDependencyTest extends BaseTest {

    @Test
    public void verifyTitle() {
        driver.get("https://demoqa.com/webtables");
        Assert.assertEquals(driver.getTitle(), "DEMOQA");
    }

    @Test(dependsOnMethods = "verifyTitle")
    public void addRecord() {
        WebTablePage page = new WebTablePage(driver);
        page.addRecord();
    }

    @Test(dependsOnMethods = "addRecord")
    public void verifyRecord() {
        WebTablePage page = new WebTablePage(driver);
        Assert.assertTrue(page.isRecordPresent());
    }
}