package orangehrm.tests;

import orangehrm.pages.LoginPage;
import orangehrm.pages.PersonalDetailsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class PersonalDetailsTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private PersonalDetailsPage personalDetailsPage;

    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/");
        loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("Dashboard"));
        driver.findElement(By.xpath("//span[text()='My Info']")).click();

        personalDetailsPage = new PersonalDetailsPage(driver);
    }

    @Test
    public void updatePersonalDetailsTest() {
        personalDetailsPage.setFullName("Ahmed Mohamed");
        personalDetailsPage.setMaritalStatusMarried();

        personalDetailsPage.clickSave();

        personalDetailsPage.waitForSaveConfirmation();

        Assert.assertEquals(personalDetailsPage.getFullName(), "Ahmed Mohamed", "The name was not updated successfully!");
        Assert.assertEquals(personalDetailsPage.getMaritalStatus(), "Married", "The marital status was not updated!");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}