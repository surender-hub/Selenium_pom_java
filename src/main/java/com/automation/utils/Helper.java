package com.automation.utils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Helper {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//span[@class='seatLabel']/parent::button[@data-availability='true']")
    protected List<WebElement> availableSeats;


    // Constructor
    public Helper(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
        PageFactory.initElements(DriverFactory.getDriver(), this);
    }

    public static WebElement waitInFrameUntilVisible(
            WebDriver driver,
            String frameIdOrName,
            By elementLocator,
            int timeoutInSeconds
    ) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

        // 1️⃣ Switch to iframe
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIdOrName));

        // 2️⃣ Wait until element is visible
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(elementLocator)
        );
    }


    public static WebElement waitUntilVisible(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // 1️⃣ Wait for page to be fully loaded
        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );

        // 2️⃣ Wait for element to be present in DOM
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        // 3️⃣ Wait for element to be visible
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        // 4️⃣ Final defensive check (CSS/display issues)
        wait.until(driver1 -> element.isDisplayed());

        return element;
    }


    // Scroll to bottom of page
    public void scrollToBottom(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }


    /*public void selectFirstVisibleAvailableSeat() {
        // Locator for all available seats
        By seatLocator = By.xpath("//span[@class='seatLabel']/parent::button[@data-availability='true']");

        for (int attempt = 0; attempt < 2; attempt++) { // retry once if DOM refreshed
            List<WebElement> seats = driver.findElements(seatLocator);

            for (WebElement seat : seats) {
                try {
                    if (seat.isDisplayed() && seat.isEnabled()) {
                        // Scroll seat into center
                        ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block:'center', inline:'center'});", seat
                        );

                        // Small pause for React to settle
                        Thread.sleep(300);

                        // Dynamic locator using data-designator of the current seat
                        By singleSeatLocator = By.xpath(
                                ".//span[@class='seatLabel']/parent::button[@data-availability='true' and @data-designator='"
                                        + seat.getAttribute("data-designator") + "']"
                        );

                        // Click the seat using robust waitAndClick
                        waitAndClick(driver, singleSeatLocator, 30);
                        Thread.sleep(5000);

                        System.out.println("Clicked first visible available seat: " + seat.getAttribute("data-designator"));
                        return; // exit after clicking the first available seat
                    }
                } catch (StaleElementReferenceException ignored) {
                    // DOM refreshed — retry
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.err.println("No available seat could be clicked after retries.");
    }*/

    public void selectFirstVisibleAvailableSeat() {
        // Locator for all available seats
        By seatLocator = By.xpath("//span[@class='seatLabel']/parent::button[@data-availability='true']");
        // Locator for the seat number text
        By seatTextLocator = By.xpath("//span[@class='text-tertiary']");

        //By singleSeatNo = By.xpath("//i[@class='icon-seat px-1']");

        int maxAttempts = 3; // retry up to 5 times
        int attempt = 0;

        while (attempt < maxAttempts) {
            attempt++;

            List<WebElement> seats = driver.findElements(seatLocator);

            boolean clicked = false;

            for (WebElement seat : seats) {
                try {
                    if (seat.isDisplayed() && seat.isEnabled()) {
                        // Scroll seat into center
                        ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block:'center', inline:'center'});", seat
                        );

                        // Small pause for React to settle
                        Thread.sleep(300);

                        // Dynamic locator using data-designator of the current seat
                        By singleSeatLocator = By.xpath(
                                ".//span[@class='seatLabel']/parent::button[@data-availability='true' and @data-designator='"
                                        + seat.getAttribute("data-designator") + "']"
                        );

                        // Click the seat using robust waitAndClick
                        waitAndClick(driver, singleSeatLocator, 30);
                        clicked = true;
                        System.out.println("Clicked seat: " + seat.getAttribute("data-designator"));
                        break; // break inner loop after clicking
                    }
                } catch (StaleElementReferenceException ignored) {
                    // DOM refreshed — retry
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            if (clicked) {
                // After clicking, check if seat number text is non-empty
                try {
                    WebElement seatNoElement = driver.findElement(seatTextLocator);
                    String seatText = seatNoElement.getText().trim();
                    if (!seatText.isEmpty()) {
                        System.out.println("Seat found it is not empty: " + seatText);
                        return; // exit method if text is present
                    } else {
                        System.out.println("Seat number still empty, retrying...");
                    }
                } catch (NoSuchElementException e) {
                    System.out.println("Seat number element not found, retrying...");
                }
            }
        }

        System.err.println("Could not select a seat with a valid seat number after " + maxAttempts + " attempts.");
    }


    //helper.scrollByScreenPercentage(0.5);
    //helper.scrollByScreenPercentage(1.0);
    //helper.scrollByScreenPercentage(-0.5);
    public static void scrollByScreenPercentage(
            WebDriver driver,
            double percentage
    ) {
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollBy(0, window.innerHeight * arguments[0]);",
                percentage
        );
    }

    public static void scrollIframeContainer(WebDriver driver, double percentage) {

        ((JavascriptExecutor) driver).executeScript(
                """
                let scroller =
                    document.scrollingElement ||
                    document.documentElement ||
                    document.body;
    
                scroller.scrollTop += scroller.clientHeight * arguments[0];
                """,
                percentage
        );
    }

    public void scrollByScreenPercentageInFrame(
            String frameIdOrName,
            double percentage
    ) {
        // switch to iframe
        driver.switchTo().frame(frameIdOrName);

        ((JavascriptExecutor) driver).executeScript(
                "window.scrollBy(0, window.innerHeight * arguments[0]);",
                percentage
        );
    }



    public void scrollUntilVisible(By locator) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        int maxScrolls = 15;

        for (int i = 0; i < maxScrolls; i++) {

            if (!driver.findElements(locator).isEmpty()
                    && driver.findElement(locator).isDisplayed()) {
                return; // element found & visible
            }

            js.executeScript("window.scrollBy(0, window.innerHeight / 2);");
        }

        throw new RuntimeException("Element not found after scrolling: " + locator);
    }
    public static void waitAndClick(
            WebDriver driver,
            By locator,
            int timeoutSeconds
    ) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );

        try {
            // scroll element into center
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    element
            );

            // wait until clickable
            wait.until(ExpectedConditions.elementToBeClickable(element));

            element.click();

        } catch (ElementClickInterceptedException e) {

            // JS click fallback (for iframe overlays)
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    element
            );
        }
    }


    public static void waitAndSendKeys(
            WebDriver driver,
            By locator,
            String text,
            int timeoutSeconds) {

        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        element.clear();
        element.sendKeys(text);
    }

    public static void switchToNewWindowAndClick(
            WebDriver driver,
            By locator,
            int timeoutSeconds
    ) {

        String parentWindow = driver.getWindowHandle();

        // wait for new window
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(driver1 -> driver1.getWindowHandles().size() > 1);

        // switch to child window
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        // wait and click
        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.elementToBeClickable(locator));

        element.click();

        // switch back to parent
        driver.switchTo().window(parentWindow);
    }

    public static void selectFutureDate(WebDriver driver, int daysAfter) {

        LocalDate futureDate = LocalDate.now().plusDays(daysAfter);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale.ENGLISH);

        String ariaLabel = futureDate.format(formatter);
        System.out.println("Date format: " + ariaLabel);

        //By dateXpath = By.xpath("//span[@role='button' and @aria-label='" + ariaLabel + "']");
        By dateXpath = By.xpath("//span[@aria-label='" + ariaLabel + "']");


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dateElement =
                wait.until(ExpectedConditions.elementToBeClickable(dateXpath));

        dateElement.click();
    }

    public static void switchToPopupClickAndReturn(
            WebDriver driver,
            By elementToClick,
            int timeoutSeconds
    ) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        String parentWindow = driver.getWindowHandle();

        // 1️⃣ Wait for popup window
        wait.until(d -> d.getWindowHandles().size() > 1);

        String popupWindow = null;
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                popupWindow = window;
                break;
            }
        }

        if (popupWindow == null) {
            throw new RuntimeException("❌ Popup window not found");
        }

        // 2️⃣ Switch to popup
        driver.switchTo().window(popupWindow);

        // 3️⃣ Wait + scroll + click
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(elementToClick));
        wait.until(ExpectedConditions.elementToBeClickable(element));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }

        System.out.println("✔ Clicked element in popup");

        // 4️⃣ Wait until popup closes automatically
        wait.until(d -> d.getWindowHandles().size() == 1);

        // 5️⃣ Switch back to parent
        driver.switchTo().window(parentWindow);

        System.out.println("✔ Returned to parent window");
    }

    public static void acceptCookiesIfPresent(WebDriver driver, int timeoutInSeconds) {

        By acceptBtn = By.xpath(
                "//button[contains(@class,'accept-cookies__block--btn') and normalize-space()='Accept']"
        );

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

            WebElement button = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(acceptBtn)
            );

            // Scroll into view
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", button);

            // Click using JS to avoid overlay / intercept issues
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", button);

            System.out.println("✔ Cookies accepted");

        } catch (TimeoutException e) {
            // Popup not present – safe to ignore
            System.out.println("ℹ Cookies popup not displayed");
        }
    }


}
