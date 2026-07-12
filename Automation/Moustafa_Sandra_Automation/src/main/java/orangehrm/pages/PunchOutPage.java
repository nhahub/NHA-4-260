
package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

    public class PunchOutPage {
        private WebDriver driver;

        private By dateInput = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/div/form/div[1]/div/div[2]/div/div[2]/div/div/input");
        private By timeInput = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/input");
        private By punchOutButton = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/div/form/div[3]/button");

        public PunchOutPage(WebDriver driver) {
            this.driver = driver;
        }

        public void setDate(String date) {
            driver.findElement(dateInput).clear();
            driver.findElement(dateInput).sendKeys(date);
        }

        public void setTime(String time, String period) {
            driver.findElement(timeInput).clear();
            driver.findElement(timeInput).sendKeys(time + " " + period);
        }

        public void clickPunchOut() {
            driver.findElement(punchOutButton).click();
        }
    }