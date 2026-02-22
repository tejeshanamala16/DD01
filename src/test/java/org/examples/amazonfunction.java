package org.examples;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import java.util.Objects;

public class amazonfunction {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
    }

    @Test(priority = 1)
    public void verifyTitle() {
        Assert.assertTrue(Objects.requireNonNull(driver.getTitle()).contains("Amazon"));
    }

    @Test(priority = 2)
    public void verifyProductById() {
        driver.get("https://www.amazon.in/dp/B0C7SGR9XK");
        Assert.assertTrue(driver.findElement(By.id("productTitle")).isDisplayed());
    }

    @Test(priority = 3)
    public void searchCategory() {
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptops");
        driver.findElement(By.id("nav-search-submit-button")).click();
        Assert.assertTrue(Objects.requireNonNull(driver.getTitle()).contains("Laptops"));
    }

    @Test(priority = 4)
    public void checkScrolling() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        js.executeScript("window.scrollBy(0,-500)");
        Assert.assertFalse(0 >= (Long) js.executeScript("return document.body.scrollHeight"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
