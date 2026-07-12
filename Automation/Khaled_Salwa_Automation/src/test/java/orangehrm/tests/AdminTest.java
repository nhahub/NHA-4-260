package orangehrm.tests;

import orangehrm.pages.AdminPage;
import orangehrm.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class AdminTest {
    private WebDriver driver;
    private AdminPage adminPage;
    private LoginPage loginPage;


    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);
        loginPage.login("admin", "admin123");
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/saveSystemUser");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewLocations");
    }

    @Test
    public void AddUser() {
        adminPage.clickAddButton();
        adminPage.addNewUser("kiran  kumar", "kiran", "kiran@111");
        adminPage.clickSaveButton();
    }



    @Test
    public void DeleteLocation() {
        adminPage.DeleteLocation();
        adminPage.clickDeleteButton("HQ - CA, USA");


    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }









    }


