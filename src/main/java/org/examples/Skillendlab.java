package org.examples;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Skillendlab {
    public static void main(String[] args) {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        String pageTitle = driver.getTitle();
        System.out.println(" Title: " + pageTitle);
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("apple watch");
        driver.findElement(By.id("nav-search-submit-button")).submit();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,3000);");
        js.executeScript("window.scrollBy(0,-2000);");
    }
}


