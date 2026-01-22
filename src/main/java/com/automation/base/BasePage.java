package com.automation.base;

import com.automation.utils.DriverFactory;
import com.automation.utils.Helper;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class BasePage {
    protected WebDriver driver;
    protected Helper helper;

    // ✅ Common locator for all pages
    @FindBy(xpath = "//span[@id='loginButton']")
    protected WebElement loginButton;
    @FindBy(xpath = "//span[@aria-hidden='true']")
    protected WebElement uatPopup;
    @FindBy(xpath = "//span[normalize-space()='To']")
    protected WebElement toSearch;
    @FindBy(xpath = "//div[contains(@aria-label,'Empty')]//input[contains(@placeholder,'Start typing..')]")
    protected WebElement searchCity;
    @FindBy(xpath = "(//div[contains(@class,'city-selection__list-item--info')])[1]")
    protected WebElement selectCity;
    @FindBy(xpath = "//button[normalize-space()='Search']")
    protected WebElement searchButton;
  /*  @FindBy(xpath = "//b[normalize-space()='Fly Your Way']")
    protected WebElement flyYourWayText;*/
    @FindBy(xpath = "(//span[normalize-space()='Economy']/following-sibling::div/div[contains(text(),'₹')])[1]")
    protected WebElement economyFlight;
    @FindBy(xpath = "//span[normalize-space()='Departure']")
    protected WebElement departureDate;
    @FindBy(xpath = "//p[normalize-space()='TOTAL FARE']/parent::div/following-sibling::div//button[contains(.,'Next')]")
    protected WebElement nextButton;
   /* @FindBy(xpath = "//div[normalize-space()='Enter passenger details']")
    protected WebElement enterPassDetailsText;*/

    @FindBy(xpath = "//input[@id='userFields.0.gender-Male']")
    protected WebElement maleCheckBox;
    @FindBy(xpath = "//input[@placeholder='First and Middle Name']")
    protected WebElement firstName;
    @FindBy(xpath = "//input[@placeholder='Last Name']")
    protected WebElement lastName;
    @FindBy(xpath = "//input[@placeholder='Date of Birth (Optional)']")
    protected WebElement dateOfBirth;
    @FindBy(xpath = "//input[@placeholder='Primary contact number']")
    protected WebElement contactNumber;
    @FindBy(xpath = " //input[@placeholder='Email Id']")
    protected WebElement emailId;
    @FindBy(xpath = "//span[@id='privacyPolicy-label' and @role='checkbox']")
    protected WebElement allowCheckBox;
    @FindBy(xpath = "//button[normalize-space()='Next']")
    protected WebElement nextButtonPassengerPage;
    /* @FindBy(xpath = "//button[contains(text(),'Back to passenger')]")
     protected WebElement addonPageText;
     @FindBy(xpath = "//h3[normalize-space()='Seat types']")
     protected WebElement SeatPageText;*/
    @FindBy(xpath = "//button[normalize-space()='Next']")
    protected WebElement skipToPayment;

   /* @FindBy(xpath = "//article[normalize-space()='Payment options']")
    protected WebElement paymentOptions;*/
  /*  @FindBy(xpath = "//div[@class='textView']/child::article[@role='none' and normalize-space()='Net banking']")
    protected WebElement netBanking;
    @FindBy(xpath = "//input[@placeholder='Select bank']")
    protected WebElement selectBank;
    @FindBy(xpath = "//article[normalize-space()='Avenue Test']")
    protected WebElement avenueTest;
    @FindBy(xpath = "(//article[@role='none' and normalize-space()='Pay'])[1]")
    protected WebElement payButton;
    @FindBy(xpath = "//button[@id='btn']")
    protected WebElement sendResponseButton;*/

    By enterPassDetailsText = By.xpath("//div[normalize-space()='Enter passenger details']");
    By addonPageText = By.xpath("//button[contains(text(),'Back to passenger')]");
    By SeatPageText = By.xpath("//h3[normalize-space()='Seat types']");
    By almostThere = By.xpath("//*[contains(normalize-space(), 'Almost there')]");
    By paymentOptions = By.xpath("//article[contains(normalize-space(), 'Payment options')]");
    By netBanking = By.xpath("//div[@class='textView']/child::article[@role='none' and normalize-space()='Net banking']");
    By selectBank = By.xpath("//input[@placeholder='Select bank']");
    By avenueTest = By.xpath("//article[normalize-space()='Avenue Test']");
    By payButton = By.xpath("//article[text()='Pay ']/parent::div");
    By sendResponseBtn = By.xpath("//button[.//text()[contains(.,'Send Response')]]");
    By singleSeatNo = By.xpath("//i[@class='icon-seat px-1']");
    By flyYourWayText = By.xpath("//b[normalize-space()='Fly Your Way']");
    By pnrLocator = By.xpath("//span[contains(normalize-space(),'PNR:')]");

   /* @FindBy(xpath = "//span[contains(text(),'PNR:')]")
    protected WebElement pnrString;*/

 /*   WebElement payBtn = driver.findElement(
            By.xpath("//div[@role='button' and @testid='btn_common_pay']")
    );
*/

    By noteHeader = By.xpath("//h4[normalize-space()='Note:']");

    /*@FindBy(id = "loginButton")
    protected WebElement loginButton;
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.helper = new Helper(driver, 30);
        PageFactory.initElements(driver, this);
    }

    public void clickLogins() throws InterruptedException {
        loginButton.click();
    }

    public void closeUatAppPopup() throws InterruptedException {
        Thread.sleep(1000);
        uatPopup.click();
    }

    public void oneWayToSearchPage() throws InterruptedException {
        toSearch.click();
        searchCity.sendKeys("Mumbai");
        selectCity.click();
        Thread.sleep(2000);
        departureDate.click();
        Thread.sleep(2000);
        Helper.selectFutureDate(DriverFactory.getDriver(), 2);
        Thread.sleep(2000);
        searchButton.click();
        Helper.waitUntilVisible(driver, flyYourWayText);
        //flyYourWayVisible();
        Thread.sleep(2000);
        economyFlight.click();
        Thread.sleep(2000);
        nextButton.click();
        Helper.waitUntilVisible(driver, enterPassDetailsText);
        //helper.waitUntilVisible(enterPassDetailsText);
        maleCheckBox.click();
        firstName.sendKeys("Surender");
        lastName.sendKeys("Pal");
        dateOfBirth.sendKeys("15/07/1991");
        contactNumber.sendKeys("8265858568");
        emailId.sendKeys("surendra.pal578@gmail.com");
        Thread.sleep(2000);
        helper.scrollToBottom(DriverFactory.getDriver());
        Thread.sleep(2000);
        allowCheckBox.click();
        nextButtonPassengerPage.click();
        Thread.sleep(2000);
        Helper.waitUntilVisible(driver, addonPageText);
        Thread.sleep(2000);
        nextButtonPassengerPage.click();
        Thread.sleep(2000);
        Helper.waitUntilVisible(driver, SeatPageText);
        Thread.sleep(2000);
        helper.selectFirstVisibleAvailableSeat();
        Thread.sleep(2000);
        skipToPayment.click();
        Thread.sleep(2000);
        WebElement header = Helper.waitInFrameUntilVisible(
                driver,
                "indigo-payment-iframe",
                paymentOptions,
                30
        );
        System.out.println("Payment options is visible");
        Helper.waitAndClick(driver, netBanking, 30);
        Helper.scrollByScreenPercentage(driver, 0.5);
        Helper.waitAndSendKeys(driver, selectBank, "avenue", 30);
        Helper.scrollByScreenPercentage(driver, 1.0);
        Helper.waitAndClick(driver, avenueTest, 30);
        Helper.waitAndClick(driver, payButton, 30);
        driver.switchTo().defaultContent();
        Helper.switchToPopupClickAndReturn(driver, sendResponseBtn, 30);
        Helper.waitUntilVisible(driver, pnrLocator);
        WebElement pnrElement = driver.findElement(pnrLocator);
        String pnrText = pnrElement.getText();   // "PNR: GQ4DPS"
        String pnr = pnrText.split(":")[1].trim();
        System.out.println("PNR : "+pnr);
        Thread.sleep(10000);
    }

   /* public void flyYourWayVisible() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(flyYourWayText));
    }*/

    public void acceptCookiesIfPresent() {

        By acceptBtn = By.xpath(
                "//button[contains(@class,'accept-cookies__block--btn') and normalize-space()='Accept']"
        );

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement button = wait.until(
                    ExpectedConditions.presenceOfElementLocated(acceptBtn)
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", button);
            Thread.sleep(2000);
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", button);
            Thread.sleep(2000);

        } catch (TimeoutException | InterruptedException ignored) {
            // Cookie popup not present
        }
    }
}