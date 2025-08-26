package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertClass {

    static WebDriver driver;


    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        // Click button to trigger alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        // Switch to alert
        Alert alert = driver.switchTo().alert();

        // Get alert text
        System.out.println("Alert text: " + alert.getText());

        // Accept the alert (click OK)
        alert.accept();

        // Wait to see result
        try {
            Thread.sleep(2000);
        } catch (Exception e) {

        }


        // Trigger confirm alert
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        alert = driver.switchTo().alert();

        System.out.println("Confirm alert text: " + alert.getText());

        // Dismiss the alert (click Cancel)
        alert.dismiss();

        try {
            Thread.sleep(2000);
        } catch (Exception e) {

        }


        // Trigger prompt alert
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        alert = driver.switchTo().alert();

        System.out.println("Prompt alert text: " + alert.getText());

        // Send text to prompt alert
        alert.sendKeys("Hello from Selenium!");

        // Accept the prompt
        alert.accept();

        try {
            Thread.sleep(2000);
        } catch (Exception e) {

        }


        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }
}
