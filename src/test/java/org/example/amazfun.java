import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeClass;

import static org.example.BaseTest.driver;

@BeforeClass
public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.amazon.in/");
}
