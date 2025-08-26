package TestNG;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;


public class Test {

    WebDriver driver;

    @org.junit.Test
    public void verifyTitleTest() {
        String expectedTitle = "Example Domain";
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);
        Assert.assertEquals(actualTitle, expectedTitle, "Title does not match!");
    }
}
