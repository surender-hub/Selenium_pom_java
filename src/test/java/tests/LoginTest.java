package tests;
import base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.utils.DriverFactory;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, enabled = false)
    public void verifyValidLogin() throws InterruptedException {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.closeUatAppPopup();
        loginPage.clickLogin();
        loginPage.enterMobileNumber("8265858568");
        Thread.sleep(1000);
        //loginPage.login("testuser", "password123");
    }

    @Test(priority = 2)
    public void oneWayPnrSeatSelection() throws InterruptedException {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.oneWayToSearchPage();
    }

}
