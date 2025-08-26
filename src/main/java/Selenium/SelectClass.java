package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass {
    static WebDriver driver;


    /// /***
    ///
    ///
    /// Interview-Friendly Summary
    ///
    /// If <select> exists → use Select class.
    ///
    /// If no <select> → use click + XPath/CSS to pick the option.
    ///
    /// If dynamic list → store in List<WebElement> and loop.
    ///
    /// If searchable dropdown → use sendKeys.
    ///
    /// If hover menu → use Actions.*///

    public static void main(String[] args) {
        // Automatically download and setup the ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        driver.get("https://www.seleniumeasy.com/test/basic-select-dropdown-demo.html");

        // Locate the dropdown element (select tag)
        WebElement dropdown = driver.findElement(By.id("select-demo"));

        // Create Select object
        Select select = new Select(dropdown);

        // Select by visible text
        select.selectByVisibleText("Tuesday");


        // Select by index (0-based)
        select.selectByIndex(4); // Selects 'Thursday'


        // Select by value attribute
        select.selectByValue("Friday");


        // Get the selected option text
        String selectedOption = select.getFirstSelectedOption().getText();
        System.out.println("Currently selected option: " + selectedOption);


        /**
         * Selenium Select Class Methods
         * void selectByVisibleText(String text)
         * Select option by the exact visible text.
         *
         * void selectByValue(String value)
         * Select option where the value attribute matches.
         *
         * void selectByIndex(int index)
         * Select option by zero-based index.
         *
         * void deselectByVisibleText(String text)
         * Deselect option by visible text (only for multi-select).
         *
         * void deselectByValue(String value)
         * Deselect option by value attribute (multi-select only).
         *
         * void deselectByIndex(int index)
         * Deselect option by index (multi-select only).
         *
         * void deselectAll()
         * Deselect all selected options (multi-select only).
         *
         * List<WebElement> getOptions()
         * Get all options in the dropdown.
         *
         * List<WebElement> getAllSelectedOptions()
         * Get all selected options (useful for multi-select).
         *
         * WebElement getFirstSelectedOption()
         * Get the first selected option (or only one if single-select).
         *
         * boolean isMultiple()
         * Returns true if the select supports multiple selections.*/


        if (driver != null) {
            driver.quit();
        }
        System.out.println("sdasda");
    }
}
