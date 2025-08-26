package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CertificateIssue {

    /***
     *
     * What is the certificate issue?
     * When Selenium opens a browser and the site has invalid/self-signed SSL certificates,
     * the browser often blocks access or shows warning pages.
     * This can cause your automated tests to fail when accessing such sites.
     *
     * How to fix using DesiredCapabilities?
     * You can instruct the browser to ignore SSL certificate errors by setting appropriate capabilities.
     * */


    static WebDriver driver;

    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);


        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);  // Accept insecure SSL certificates

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://self-signed.badssl.com/");

        System.out.println("Page title: " + driver.getTitle());


        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }

}
