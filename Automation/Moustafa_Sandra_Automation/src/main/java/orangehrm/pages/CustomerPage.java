package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerPage {
    private WebDriver driver;

    private By addButton = By.xpath("//div[contains(@class,'orangehrm-header-container')][.//h6[normalize-space()='Customers']]//button[normalize-space()='Add']");
    private By nameInput = By.xpath("//label[normalize-space()='Name']/following::input[1]");
    private By saveButton = By.xpath("//button[@type='submit' and normalize-space()='Save']");

    public CustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }
}