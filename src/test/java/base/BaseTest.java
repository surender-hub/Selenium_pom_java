package base;
import com.automation.base.BasePage;
import com.automation.utils.DriverFactory;
import com.automation.utils.Helper;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {


    @Parameters("browser")
    @BeforeMethod
    public void setUp(String browser) throws InterruptedException {
        DriverFactory.initDriver(browser);   // 1️⃣ Create driver
        BasePage basePage = new BasePage(DriverFactory.getDriver());
        DriverFactory.getDriver().get("https://s6web-uat.goindigo.in/"); // 3️⃣ Open URL
        DriverFactory.getDriver().manage().window().maximize(); // 4️⃣ Maximize window
        basePage.closeUatAppPopup();
        basePage.acceptCookiesIfPresent();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();           // 5️⃣ Quit driver
    }
}
