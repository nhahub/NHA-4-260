package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TopBarPage {
    private WebDriver driver;

    private By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private By logoutLink = By.xpath("//a[@href='/web/index.php/auth/logout']");

    public TopBarPage(WebDriver driver) {
        this.driver = driver;
    }

    public void logout() {
        driver.findElement(userDropdown).click();
        driver.findElement(logoutLink).click();
    }
}