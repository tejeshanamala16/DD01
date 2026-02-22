package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;

public class OrangeHRMLoginTest {

    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //  Test Cases
        runTest("TC_001", "Valid Login", "Admin", "admin123", true);
        runTest("TC_002", "Invalid Password", "Admin", "wrong123", false);
        runTest("TC_003", "Invalid Username", "WrongUser", "admin123", false);
        runTest("TC_004", "Empty Fields", "", "", false);
        runTest("TC_005", "Only Username", "Admin", "", false);
        runTest("TC_006", "Special Characters", "@@@@", "####", false);

        driver.quit();
    }

    //  Test Runner
    public static void runTest(String testId, String testName, String usernameValue, String passwordValue, boolean expectedSuccess) {

        try {
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            // Username
            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            username.clear();
            username.sendKeys(usernameValue);

            // Password
            WebElement password = driver.findElement(By.name("password"));
            password.clear();
            password.sendKeys(passwordValue);

            // Login button
            WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
            loginBtn.click();

            boolean loginSuccess = false;

            // Wait for either success OR error
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class,'oxd-alert-content-text')]"))
            ));

            // Check Dashboard
            try {
                driver.findElement(By.xpath("//h6[text()='Dashboard']"));
                loginSuccess = true;
            } catch (Exception ignored) {}

            // ✅ VALID LOGIN
            if (expectedSuccess && loginSuccess) {

                System.out.println(testName + " ✅ PASSED");
                logResult(testId, testName, "PASS", "Login successful");

                // 🔥 Logout
                logout();

            }
            // ✅ NEGATIVE TEST
            else if (!expectedSuccess && !loginSuccess) {

                WebElement errorMsg = driver.findElement(
                        By.xpath("//p[contains(@class,'oxd-alert-content-text')]")
                );

                System.out.println(testName + " ✅ PASSED (Negative)");
                System.out.println("Error Message: " + errorMsg.getText());

                logResult(testId, testName, "PASS", "Validation working: " + errorMsg.getText());

            }
            // ❌ FAIL
            else {
                throw new Exception("Unexpected result");
            }

        } catch (Exception e) {

            String errorMsg = (e.getMessage() != null) ? e.getMessage() : "Unknown error";

            System.out.println(testName + " ❌ FAILED");

            String screenshot = takeScreenshot(driver, testId);

            logResult(testId, testName, "FAIL", errorMsg + " | Screenshot: " + screenshot);
        }
    }

    //  Logout Method
    public static void logout() {
        try {
            WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("oxd-userdropdown-tab")
            ));
            profile.click();

            WebElement logout = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[text()='Logout']")
            ));
            logout.click();

            wait.until(ExpectedConditions.urlContains("login"));

            System.out.println("Logout Successful ✅");

        } catch (Exception e) {
            System.out.println("Logout Failed ❌");
        }
    }

    //  Screenshot
    public static String takeScreenshot(WebDriver driver, String name) {
        String path = "screenshots";
        new File(path).mkdir();

        String filePath = path + "/" + name + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File(filePath);

            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return filePath;
    }

    //  CSV Logger
    public static void logResult(String testId, String testName, String status, String message) {
        try {
            File file = new File("test_results.csv");
            boolean newFile = file.createNewFile();

            PrintWriter pw = new PrintWriter(new FileWriter(file, true));

            if (newFile) {
                pw.println("TestID,TestName,Status,Message,Timestamp");
            }

            message = message.replace(",", ";");

            pw.println(testId + "," + testName + "," + status + "," + message + "," + LocalDateTime.now());

            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}