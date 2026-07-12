package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAttendanceRecordsPage {
    private WebDriver driver;

    private By dateFilter = By.xpath("//label[normalize-space()='Date']/following::input[1]");
    private By viewButton = By.xpath("//button[@type='submit' and normalize-space()='View']");
    private By durationCell = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div[2]/div[3]/div/div[2]/div/div/div[6]/div");

    public MyAttendanceRecordsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void filterByDate(String date) {
        driver.findElement(dateFilter).clear();
        driver.findElement(dateFilter).sendKeys(date);
        driver.findElement(viewButton).click();
    }

    public String getLatestRecordDuration() {
        return driver.findElement(durationCell).getText();
    }
}