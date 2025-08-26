package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandleClass {

    /**
     *
     * What is a Window Handle?
     * Each browser window or tab has a unique string ID called a window handle.
     * Selenium uses these handles to switch control between multiple windows/tabs.
     *
     * Key Methods for Window Handling
     * ---Method	                               ---Description
     * driver.getWindowHandle()	                   Returns the current window handle (String)
     * driver.getWindowHandles()	               Returns a set of all open window handles
     * driver.switchTo().window(String handle)	   Switches focus to the specified window by handle
     *
     *
     * **/

    static WebDriver driver;

    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);


        driver.get("https://the-internet.herokuapp.com/windows");

        // Click link that opens new window
        driver.findElement(By.linkText("Click Here")).click();

        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        // Switch to new window
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        System.out.println("New window title: " + driver.getTitle());

        // Close new window
        driver.close();

        // Switch back to original window
        driver.switchTo().window(originalWindow);

        System.out.println("Back to original window title: " + driver.getTitle());




        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }
}
