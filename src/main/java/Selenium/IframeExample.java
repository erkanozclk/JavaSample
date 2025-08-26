package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeExample {

    /**
     * What is an iframe?
     * An iframe (inline frame) embeds another HTML page inside the current page.
     * Elements inside an iframe belong to a different document context.
     * Selenium cannot directly access elements inside an iframe unless you switch to it.
     *
     * */

    static WebDriver driver;

    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);


        driver.get("https://the-internet.herokuapp.com/iframe");

        // Switch to iframe by id
        driver.switchTo().frame("mce_0_ifr");

        // Interact inside iframe
        WebElement editor = driver.findElement(By.id("tinymce"));
        editor.clear();
        editor.sendKeys("Hello from inside the iframe!");

        // Switch back to main document
        driver.switchTo().defaultContent();

        System.out.println("Back to main content");


        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }


}
