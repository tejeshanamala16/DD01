package org.examples;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class Skillin {
    public static void main(String[] args) {
        WebDriver driver;
        
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        try {
            driver.get("https://www.amazon.in/");
            driver.manage().window().maximize();


            String pageTitle = driver.getTitle();
            System.out.println("Title: " + pageTitle);


            driver.findElement(By.id("twotabsearchtextbox")).sendKeys("apple watch");
            driver.findElement(By.id("nav-search-submit-button")).submit();


            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,3000);");
            js.executeScript("window.scrollBy(0,-2000);");


            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\Users\\Anama\\IdeaProjects\\LAB1\\screenshots\\amazon_screenshot.png");


            dest.getParentFile().mkdirs();
            FileHandler.copy(src, dest);

            System.out.println("✅ Screenshot saved at: " + dest.getAbsolutePath());
        }
        catch (IOException e) {
            System.out.println("❌ Error while saving screenshot: " + e.getMessage());
        }
        finally {
            // Close browser
            driver.quit();
        }
    }
}
