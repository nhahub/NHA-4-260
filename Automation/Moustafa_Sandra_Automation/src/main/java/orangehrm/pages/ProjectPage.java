package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProjectPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By addButton = By.xpath("//div[contains(@class,'orangehrm-header-container')]//button[normalize-space()='Add']");
    private By projectNameInput = By.xpath("//label[normalize-space()='Name']/following::input[1]");
    private By customerInput = By.xpath("//label[normalize-space()='Customer Name']/following::input[@placeholder='Type for hints...'][1]");
    private By saveButton = By.xpath("//button[@type='submit' and normalize-space()='Save']");
    private By addActivityButton = By.xpath("//div[contains(@class,'orangehrm-header-container')][.//h6[normalize-space()='Activities']]//button[normalize-space()='Add']");
    private By activityNameInput = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//label[normalize-space()='Name']/following::input[1]");
    private By activityModalSaveButton = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//button[@type='submit' and normalize-space()='Save']");

    public ProjectPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public void enterProjectName(String name) {
        driver.findElement(projectNameInput).sendKeys(name);
    }

    public void setCustomer(String customerName) {
        driver.findElement(customerInput).sendKeys(customerName);

        By option = By.xpath("//div[contains(@class,'oxd-autocomplete-option')][normalize-space()='" + customerName + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        driver.findElement(option).click();
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public void addActivity(String activityName) {
        driver.findElement(addActivityButton).click();
        driver.findElement(activityNameInput).sendKeys(activityName);
        driver.findElement(activityModalSaveButton).click();
    }
}