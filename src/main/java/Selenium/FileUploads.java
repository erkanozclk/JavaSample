package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploads {

    /**
     * How to upload files in Selenium?
     * For <input type="file"> elements, you can send the file path directly to
     * the input using .sendKeys("file_path").
     * No need to interact with native file dialogs (which Selenium can’t control).
     * Works only if the file upload uses a standard file input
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

        driver.get("https://the-internet.herokuapp.com/upload");

        // Locate file input element
        WebElement uploadInput = driver.findElement(By.id("file-upload"));

        // Send absolute path of the file to upload
        uploadInput.sendKeys("C:\\path\\to\\your\\file.txt");

        // Click upload button
        driver.findElement(By.id("file-submit")).click();


        // Verify upload success
        String uploadedText = driver.findElement(By.tagName("h3")).getText();
        System.out.println("Upload result: " + uploadedText);




        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }
}
