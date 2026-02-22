package org.learnathon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SlackMessageTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://slack.com/signin");
    }

    @Test
    public void sendMessageTest() throws InterruptedException {

        // ===== LOGIN =====
        driver.findElement(By.id("domain")).sendKeys("your-workspace");
        driver.findElement(By.id("submit_team_domain")).click();

        Thread.sleep(3000);

        driver.findElement(By.id("email")).sendKeys("your_email");
        driver.findElement(By.id("password")).sendKeys("your_password");
        driver.findElement(By.id("signin_btn")).click();

        Thread.sleep(6000);

        // ===== OPEN CHANNEL =====
        driver.findElement(By.xpath("//span[text()='general']")).click();

        Thread.sleep(3000);

        // ===== SEND MESSAGE =====
        WebElement messageBox =
                driver.findElement(By.xpath("//div[@role='textbox']"));

        messageBox.sendKeys("Automation Test Message");

        driver.findElement(By.xpath("//button[@aria-label='Send message']")).click();

        Thread.sleep(3000);

        // ===== VERIFY MESSAGE SENT =====
        WebElement lastMessage =
                driver.findElement(By.xpath("(//div[contains(@class,'message')])[last()]"));

        Assert.assertTrue(lastMessage.getText().contains("Automation Test Message"));

        System.out.println("✅ Message Sent Successfully");
    }

    @AfterMethod
    public void teardown() {

        driver.quit();
    }
}