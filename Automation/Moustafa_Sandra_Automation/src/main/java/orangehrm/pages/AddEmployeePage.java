package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {
    private WebDriver driver;

    private By firstNameInput = By.name("firstName");
    private By lastNameInput = By.name("lastName");
    private By employeeIdInput = By.xpath("//label[normalize-space()='Employee Id']/following::input[1]");
    private By createLoginToggle = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label");
    private By usernameInput = By.xpath("//label[normalize-space()='Username']/following::input[1]");
    private By passwordInput = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input");
    private By confirmPasswordInput = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input");
    private By saveButton = By.xpath("//button[@type='submit' and normalize-space()='Save']");

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void enterEmployeeId(String employeeId) {
        driver.findElement(employeeIdInput).clear();
        driver.findElement(employeeIdInput).sendKeys(employeeId);
    }

    public void clickCreateLoginToggle() {
        driver.findElement(createLoginToggle).click();
    }

    public void enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void enterConfirmPassword(String password) {
        driver.findElement(confirmPasswordInput).sendKeys(password);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }
}