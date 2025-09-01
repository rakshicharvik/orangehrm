package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class LogoPageTest extends BaseTest {
    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void verifyLogoIsDisplayed() {
        Assert.assertTrue(loginPage.isLogoDisplayed(), "Logo is not displayed on login page");
    }

    @Test
    public void verifyLoginPageIsDisplayed() {
        Assert.assertTrue(loginPage.isAtLoginPage(), "Login page is not displayed");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
