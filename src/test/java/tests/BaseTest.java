package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class BaseTest {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();  // ensures driver is on PATH
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("🔹 Browser launched and navigated to login page.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null)
        	{
        	driver.quit();
        System.out.println("🔹 Browser closed.");
        	}
    }
}
