package orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {
    private WebDriver driver;
    private By addButton = By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary");

    private By userRoleDropdown = By.xpath("//label[text()='User Role']/ancestor::div[contains(@class,'oxd-input-group')]//div[@class='oxd-select-text-input']");

    private By adminOption = By.xpath("//div[@role='listbox']//*[text()='Admin']");

    private By statusDropdown = By.xpath("//label[text()='Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[@class='oxd-select-text-input']");

    private By enabledOption = By.xpath("//div[@role='listbox']//*[text()='Enabled']");

    private By employeeNameField = By.xpath("//label[contains(text(),'Employee Name')]/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private By usernameField = By.xpath("//label[contains(text(),'Username')]/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private By passwordField = By.xpath("//label[contains(text(),'Password') and not(contains(text(),'Confirm'))]/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private By confirmPasswordField = By.xpath("//label[contains(text(),'Confirm Password')]/ancestor::div[contains(@class,'oxd-input-group')]//input");

    private By saveButton = By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

   private By deleteButton = By.cssSelector(".oxd-icon.bi-trash");
   private By ConfirmDeleteButton = By.xpath("//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]");
   private By OrganizationDropdown= By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]/span");
   private By LocationOption = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]/ul/li[2]/a");

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddButton() {
        driver.findElement(addButton).click();
    }

    public void clickDeleteButton(String LocationName){

       String xPathExpression="/html/body/div/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div/div[1]";
       driver.findElement(By.xpath(xPathExpression)).click();
        driver.findElement(deleteButton).click();
        driver.findElement(ConfirmDeleteButton).click();
    }

    public void DeleteLocation(){
driver.findElement(OrganizationDropdown).click();
driver.findElement(LocationOption).click();
    }


    public void addNewUser(String empName, String uName, String pass) {

        driver.findElement(userRoleDropdown).click();
        driver.findElement(adminOption).click();

        driver.findElement(employeeNameField).sendKeys(empName);
        driver.findElement(usernameField).sendKeys(uName);

        driver.findElement(statusDropdown).click();
        driver.findElement(enabledOption).click();

        driver.findElement(passwordField).sendKeys(pass);
        driver.findElement(confirmPasswordField).sendKeys(pass);

    }
    public void clickSaveButton() {
        driver.findElement(saveButton).click();
    }
}