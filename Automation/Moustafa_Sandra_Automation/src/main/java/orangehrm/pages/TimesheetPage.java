package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class TimesheetPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By periodDateInput = By.xpath("//p[normalize-space()='Timesheet Period']/following::input[1]");
    private By noTimesheetAlert = By.xpath("//p[normalize-space()='No Timesheets Found']");
    private By createTimesheetButton = By.xpath("//button[normalize-space()='Create Timesheet']");
    private By editButton = By.xpath("//button[normalize-space()='Edit']");
    private By saveButton = By.xpath("//button[normalize-space()='Save']");
    private By submitButton = By.xpath("//button[normalize-space()='Submit']");
    private By addRowButton = By.xpath("//p[normalize-space()='Add Row']/preceding-sibling::button");
    private By dataRows = By.xpath("//table[contains(@class,'orangehrm-timesheet-table')]//tbody/tr[.//div[contains(@class,'oxd-autocomplete-wrapper')]]");

    public TimesheetPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void setPeriodDate(String date) {
        driver.findElement(periodDateInput).clear();
        driver.findElement(periodDateInput).sendKeys(date);
    }

    public boolean isTimesheetMissing() {
        return !driver.findElements(noTimesheetAlert).isEmpty();
    }

    public void clickCreateTimesheet() {
        driver.findElement(createTimesheetButton).click();
    }

    public void clickEdit() {
        driver.findElement(editButton).click();
    }

    public void addRow() {
        driver.findElement(addRowButton).click();
    }

    // rowNumber starts at 1 (first row, second row, ...)
    private WebElement getRow(int rowNumber) {
        List<WebElement> rows = driver.findElements(dataRows);
        return rows.get(rowNumber - 1);
    }

    public void setProject(int rowNumber, String projectName) {
        WebElement row = getRow(rowNumber);
        WebElement input = row.findElement(By.xpath(".//input[@placeholder='Type for hints...']"));
        input.sendKeys(projectName.substring(0, projectName.length() - 1));

        By firstOption = By.xpath("(//div[contains(@class,'oxd-autocomplete-option')])[1]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstOption));
        driver.findElement(firstOption).click();
    }

    public void setActivity(int rowNumber, String activityName) {
        WebElement row = getRow(rowNumber);
        WebElement trigger = row.findElement(By.xpath(".//div[contains(@class,'oxd-select-text-input')]"));
        trigger.click();

        By option = By.xpath("//div[contains(@class,'oxd-select-option')]//span[normalize-space()='" + activityName + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        driver.findElement(option).click();
    }

    // dayNumber starts at 1 (Monday = 1, Tuesday = 2, ...)
    public void setHours(int rowNumber, int dayNumber, String hours) {
        WebElement row = getRow(rowNumber);
        List<WebElement> durationInputs = row.findElements(By.xpath(".//td[contains(@class,'--duration-input')]//input"));
        WebElement field = durationInputs.get(dayNumber - 1);
        field.clear();
        field.sendKeys(hours);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }
}