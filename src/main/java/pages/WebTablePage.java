package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablePage {

    WebDriver driver;

    public WebTablePage(WebDriver driver) {
        this.driver = driver;
    }

    By addBtn = By.id("addNewRecordButton");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By age = By.id("age");
    By salary = By.id("salary");
    By department = By.id("department");
    By submit = By.id("submit");
    By tableBody = By.className("rt-tbody");

    public void addRecord() {
        driver.findElement(addBtn).click();
        driver.findElement(firstName).sendKeys("Shruthi");
        driver.findElement(lastName).sendKeys("SS");
        driver.findElement(email).sendKeys("shruthi@test.com");
        driver.findElement(age).sendKeys("16");
        driver.findElement(salary).sendKeys("10000");
        driver.findElement(department).sendKeys("QA");
        driver.findElement(submit).click();
    }

    public boolean isRecordPresent() {
        return driver.findElement(tableBody).getText().contains("Shruthi");
    }
}