package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


public class WaitTypes {

    static WebDriver driver;

    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        /**
         *
         * What is Implicit Wait?
         * It tells WebDriver to wait a certain amount of time when trying to find
         * an element if it’s not immediately available.
         * During this time, WebDriver will poll the DOM repeatedly until
         * the element is found or the timeout expires.
         * Applies to all element searches globally for the life of
         * the WebDriver instance (or until changed).
         * Useful for handling elements that may take some time to appear.
         *
         *
         * Important Notes:
         * Implicit waits apply globally for the WebDriver instance.
         * If element is found before the timeout, it proceeds immediately.
         * Avoid mixing implicit and explicit waits together to prevent unpredictable wait times.
         *
         * */
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);


        /**
         *What is Explicit Wait?
         * Explicit wait allows you to wait for a specific condition to occur before proceeding.
         * It is applied only to specific elements or conditions.
         * Uses WebDriverWait and ExpectedConditions.
         * More flexible and precise than implicit wait.
         *
         * How it works:
         * WebDriverWait waits up to the specified timeout.
         * ExpectedConditions define the condition to wait for (here, visibility of element).
         * If condition met before timeout, it proceeds immediately.
         * If timeout reached without condition met, throws TimeoutException.
         * **/
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        // Click to start loading hidden element
        driver.findElement(By.cssSelector("#start button")).click();

        // Create explicit wait (timeout 10 seconds)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the element with id 'finish' is visible
        WebElement finishElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );

        System.out.println("Text found: " + finishElement.getText());


        /**
         * Common Selenium Explicit Wait Methods:
         * visibilityOfElementLocated(By locator) — Waits until element is present and visible
         * presenceOfElementLocated(By locator) — Waits until element is present in the DOM (may be hidden)
         * elementToBeClickable(By locator) — Waits until element is visible and clickable
         * invisibilityOfElementLocated(By locator) — Waits until element is not present or hidden
         * textToBePresentInElementLocated(By locator, String text) — Waits until specified text appears in element
         * alertIsPresent() — Waits for JavaScript alert to be present
         * frameToBeAvailableAndSwitchToIt(By locator) — Waits for frame to be available and switches to it
         * elementToBeSelected(By locator) — Waits until checkbox or radio button is selected
         * stalenessOf(WebElement element) — Waits until element is no longer attached to DOM
         *
         * */


        /**
         * What is FluentWait?
         * FluentWait is an advanced type of explicit wait that lets you:
         * Specify the maximum wait time
         * Specify the polling frequency (how often to check the condition)
         * Ignore specific exceptions while waiting (e.g., NoSuchElementException)
         * Gives you fine control over waiting,
         * useful when you want to customize wait behavior beyond default explicit waits.
         * */

        // Open a demo page with dynamic content
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        // Click the start button to trigger loading
        driver.findElement(By.cssSelector("#start button")).click();

        // Use FluentWaitUtil method to wait for the finish element
        WebElement finishElement2 = WaitTypes.waitForElementWithFluentWait(
                driver,
                By.id("finish"),
                15,   // timeout seconds
                2     // polling interval seconds
        );

        // Print the loaded text
        System.out.println("Text after wait: " + finishElement2.getText());


        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }


    /**
     * Waits until the element located by 'locator' is selected (checked).
     *
     * @param driver         The WebDriver instance
     * @param locator        The locator of the element to wait for selection
     * @param timeoutSeconds Timeout in seconds to wait
     * @return true if element is selected within timeout, false otherwise
     */
    public static boolean waitForElementToBeSelected(WebDriver driver, By locator, long timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            return wait.until(ExpectedConditions.elementToBeSelected(locator));
        } catch (Exception e) {
            System.out.println("Element was not selected within " + timeoutSeconds + " seconds: " + e.getMessage());
            return false;
        }
    }

    /**
     * Waits for an element located by the given locator using FluentWait,
     * ignoring the most common Selenium exceptions.
     *
     * @param driver     The WebDriver instance
     * @param locator    The locator of the element to wait for
     * @param timeoutSec Maximum wait time in seconds
     * @param pollingSec Polling interval in seconds
     * @return The found WebElement
     * @throws RuntimeException if element is not found within timeout
     */
    public static WebElement waitForElementWithFluentWait(WebDriver driver, By locator, long timeoutSec, long pollingSec) {
        List<Class<? extends Throwable>> ignoredExceptions = Arrays.asList(
                NoSuchElementException.class,
                StaleElementReferenceException.class,
                ElementClickInterceptedException.class
        );

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSec))
                .pollingEvery(Duration.ofSeconds(pollingSec))
                .ignoreAll(ignoredExceptions);

        return wait.until(new Function<WebDriver, WebElement>() {
            @Override
            public WebElement apply(WebDriver driver) {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed() && element.isEnabled()) {
                    return element;
                } else {
                    return null;
                }
            }
        });
    }

}
