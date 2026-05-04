package testNG.Task_3;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginDataProviderTest extends BaseTest {

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] data() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!", true},
                {"wronguser", "wrongpass", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String user, String pass, boolean valid) {

        driver.get("https://the-internet.herokuapp.com/login");
        LoginPage page = new LoginPage(driver);
        page.login(user, pass);

        if (valid) {
            Assert.assertTrue(page.getMessage().contains("You logged into a secure area"));
        } else {
            Assert.assertTrue(page.getMessage().contains("invalid"));
        }
    }
}