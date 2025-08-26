package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

    /**
     * What is Selenium Actions class?
     * Used for advanced user interactions like:
     * Mouse hover
     * Right-click (context click)
     * Double-click
     * Drag and drop
     * Keyboard actions (keydown, keyup, send keys)
     * Allows chaining multiple actions together before performing them.

     * Common Actions class methods:
     * ---Method	                  ---Description
     * moveToElement(WebElement)	  Move mouse to element (hover)
     * click()	                      Click mouse left button
     * contextClick()	              Right-click mouse
     * doubleClick()	              Double-click mouse
     * dragAndDrop(source, target)	  Drag element and drop on another
     * clickAndHold()	              Click and hold mouse button
     * release()	                  Release mouse button
     * sendKeys(CharSequence)	      Send keys to the active element
     * build()	                      Build the composite action
     * perform()	                  Perform the built action(s)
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


        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);

        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
        WebElement clickBtn = driver.findElement(By.xpath("//button[text()='Click Me']"));

        // Double click
        actions.doubleClick(doubleClickBtn).perform();


        // Right click (context click)
        actions.contextClick(rightClickBtn).perform();


        // Single click
        actions.click(clickBtn).perform();



        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }



}
