package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PersonalDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By employeeNameField = By.cssSelector(".orangehrm-horizontal-padding input.oxd-input");
    private By maritalStatusDropdown = By.xpath("//label[text()='Marital Status']/following::div[@class='oxd-select-text-input'][1]");
    private By marriedOption = By.xpath("//div[@role='listbox']//*[text()='Married']");
    private By saveButton = By.xpath("//h6[text()='Personal Details']/following::button[@type='submit'][1]");
    private By successToast = By.cssSelector(".oxd-toast--success, .oxd-toast-container");

    public PersonalDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void setFullName(String name) {
        driver.findElement(employeeNameField).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        driver.findElement(employeeNameField).sendKeys(name);
    }

    public void setMaritalStatusMarried() {
        driver.findElement(maritalStatusDropdown).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(marriedOption)).click();
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    /**
     * Waits for OrangeHRM's success toast to appear after a save action,
     * confirming the update has actually been persisted before continuing.
     * Replaces blind Thread.sleep() calls with a real, event-driven wait.
     */
    public void waitForSaveConfirmation() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
    }

    public String getFullName() {
        return driver.findElement(employeeNameField).getAttribute("value");
    }

    public String getMaritalStatus() {
        return driver.findElement(maritalStatusDropdown).getText();
    }
}