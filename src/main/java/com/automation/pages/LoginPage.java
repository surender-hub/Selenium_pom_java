package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    // Locators
    private By username = By.id("username");
    private By password = By.id("password");

    @FindBy(xpath = "//span[@id='loginButton']")
    protected WebElement loginButton;
    @FindBy(xpath = "//a[@data-login-type='loginSSOPopup']")
    protected WebElement customerLoginButton;
    @FindBy(xpath = "//input[@placeholder='Enter Mobile No. / Email Id']")
   // @FindBy(xpath = "//div[contains(@class,'design-system-input-field')]//input[@placeholder='Enter Mobile No. / Email Id']")
    protected WebElement mobileNumberInput;

    @FindBy(xpath = "//button[normalize-space()='Continue']")
    protected WebElement continueButton;



    By mobileInput = By.xpath(
            "//div[contains(@class,'design-system-input-field')]//input"
    );

    By userInput = By.xpath("//input[@name='userInput']");
    //By phoneInput = By.xpath("//input[@name='phone']");  for prod
    By phoneInput = By.xpath("//input[@type='number']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);   // ✅ calls BasePage constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterMobileNumber(String mobile) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1️⃣ First input – enter first 7 digits (8265858)
        WebElement firstInput = wait.until(
                ExpectedConditions.elementToBeClickable(userInput)
        );

        firstInput.click();
        for (int i = 0; i < 7; i++) {
            firstInput.sendKeys(String.valueOf(mobile.charAt(i)));
            Thread.sleep(150);
        }

        // 2️⃣ Wait for second phone input to appear
        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(phoneInput)
        );

        // 3️⃣ Enter ONLY last 3 digits (568)
        for (int i = 7; i < mobile.length(); i++) {
            phoneField.sendKeys(String.valueOf(mobile.charAt(i)));
            Thread.sleep(150);
        }

        // 4️⃣ Trigger validation
        phoneField.sendKeys(Keys.TAB);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() throws InterruptedException {
        Thread.sleep(2000);
        loginButton.click();
        Thread.sleep(2000);
        customerLoginButton.click();
        Thread.sleep(2000);
    }

    public void login(String user, String pass) throws InterruptedException {
        enterUsername(user);
        enterPassword(pass);
        clickLogins();
    }

    public void clickContinueButton() throws InterruptedException {
        continueButton.click();
        Thread.sleep(10000);
    }


}
