package orangehrm.tests;

import orangehrm.pages.AddEmployeePage;
import orangehrm.pages.CustomerPage;
import orangehrm.pages.LoginPage;
import orangehrm.pages.MyAttendanceRecordsPage;
import orangehrm.pages.ProjectPage;
import orangehrm.pages.PunchInPage;
import orangehrm.pages.PunchOutPage;
import orangehrm.pages.TimesheetPage;
import orangehrm.pages.TopBarPage;
import orangehrm.utils.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class tests {

    private WebDriver driver;
    private LoginPage loginPage;
    private AddEmployeePage addEmployeePage;
    private CustomerPage customerPage;
    private ProjectPage projectPage;
    private TopBarPage topBarPage;
    private PunchInPage punchInPage;
    private PunchOutPage punchOutPage;
    private MyAttendanceRecordsPage myAttendanceRecordsPage;
    private TimesheetPage timesheetPage;

    private static final String BASE_URL = "https://opensource-demo.orangehrmlive.com";
    private static final String RUN_ID   = String.valueOf(System.currentTimeMillis());

    private static final String USERNAME      = "autotester_" + RUN_ID;
    private static final String PASSWORD      = "Automation@123";
    private static final String CUSTOMER_NAME = "Automation Customer " + RUN_ID;
    private static final String PROJECT_1     = "Project Alpha " + RUN_ID;
    private static final String PROJECT_2     = "Project Beta "  + RUN_ID;


    @Parameters("browser")
    @BeforeClass
    public void setUp(@Optional("edge") String browser) {

        System.out.println("=== Running tests on browser: " + browser.toUpperCase() + " ===");

        driver = DriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage               = new LoginPage(driver);
        addEmployeePage         = new AddEmployeePage(driver);
        customerPage            = new CustomerPage(driver);
        projectPage             = new ProjectPage(driver);
        topBarPage              = new TopBarPage(driver);
        punchInPage             = new PunchInPage(driver);
        punchOutPage            = new PunchOutPage(driver);
        myAttendanceRecordsPage = new MyAttendanceRecordsPage(driver);
        timesheetPage           = new TimesheetPage(driver);

        driver.get(BASE_URL + "/web/index.php/auth/login");
        loginPage.login("Admin", "admin123");

        driver.get(BASE_URL + "/web/index.php/pim/addEmployee");
        addEmployeePage.enterFirstName("Automation");
        addEmployeePage.enterLastName("Tester");
        addEmployeePage.enterEmployeeId("AT" + RUN_ID.substring(RUN_ID.length() - 2));
        addEmployeePage.clickCreateLoginToggle();
        addEmployeePage.enterUsername(USERNAME);
        addEmployeePage.enterPassword(PASSWORD);
        addEmployeePage.enterConfirmPassword(PASSWORD);
        addEmployeePage.clickSave();

        driver.get(BASE_URL + "/web/index.php/time/viewCustomers");
        customerPage.clickAdd();
        customerPage.enterName(CUSTOMER_NAME);
        customerPage.clickSave();

        driver.get(BASE_URL + "/web/index.php/time/viewProjects");
        projectPage.clickAdd();
        projectPage.enterProjectName(PROJECT_1);
        projectPage.setCustomer(CUSTOMER_NAME);
        projectPage.clickSave();
        projectPage.addActivity("Bug Fixes");
        projectPage.addActivity("Implementation");

        driver.get(BASE_URL + "/web/index.php/time/viewProjects");
        projectPage.clickAdd();
        projectPage.enterProjectName(PROJECT_2);
        projectPage.setCustomer(CUSTOMER_NAME);
        projectPage.clickSave();
        projectPage.addActivity("Bug Fixes");
        projectPage.addActivity("Implementation");

        topBarPage.logout();
        driver.get(BASE_URL + "/web/index.php/auth/login");
        loginPage.login(USERNAME, PASSWORD);
    }


    @Test
    public void tc517_verifyDurationCalculation() {
        driver.get(BASE_URL + "/web/index.php/attendance/punchIn");
        punchInPage.setDate("2026-12-07");
        punchInPage.setTime("09:00", "AM");
        punchInPage.clickPunchIn();

        driver.get(BASE_URL + "/web/index.php/attendance/punchOut");
        punchOutPage.setDate("2026-12-07");
        punchOutPage.setTime("05:00", "PM");
        punchOutPage.clickPunchOut();

        driver.get(BASE_URL + "/web/index.php/attendance/viewMyAttendanceRecord");
        myAttendanceRecordsPage.filterByDate("2026-12-07");
        String displayedDuration = myAttendanceRecordsPage.getLatestRecordDuration().trim();

        Assert.assertEquals(displayedDuration, "8.00",
                "Expected 8.00 hours but system displayed: " + displayedDuration);
    }

    @Test
    public void tc_timesheetCreationAndSubmission() {
        driver.get(BASE_URL + "/web/index.php/time/viewMyTimesheet");
        timesheetPage.setPeriodDate("2026-05-07");

        if (timesheetPage.isTimesheetMissing()) {
            timesheetPage.clickCreateTimesheet();
        }

        timesheetPage.clickEdit();

        timesheetPage.setProject(1, PROJECT_1);
        timesheetPage.setActivity(1, "Bug Fixes");

        timesheetPage.addRow();
        timesheetPage.setProject(2, PROJECT_1);
        timesheetPage.setActivity(2, "Implementation");

        timesheetPage.addRow();
        timesheetPage.setProject(3, PROJECT_2);
        timesheetPage.setActivity(3, "Implementation");

        timesheetPage.setHours(1, 1, "03:00");
        timesheetPage.setHours(2, 1, "03:00");
        timesheetPage.setHours(3, 1, "02:00");

        timesheetPage.clickSave();

        driver.get(BASE_URL + "/web/index.php/time/viewMyTimesheet");
        timesheetPage.clickSubmit();
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
