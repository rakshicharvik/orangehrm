package tests;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.DashboardPage;
import pages.LoginPage;

import java.util.Map;
import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class DashboardTest extends BaseTest {
    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @BeforeClass
    public void setUp() {
    	WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage = new LoginPage(driver);
        dashboardPage = loginPage.login("Admin", "admin123");
    }

    @Test
    public void verifyDashboardWidgets() {
        // Get all widget statuses
        Map<String, Boolean> widgets = dashboardPage.getAllWidgetsStatus();

        // Iterate over widgets and print status
        widgets.forEach((name, visible) -> {
            System.out.println(name + " widget is visible: " + visible);
            Assert.assertTrue(visible, name + " widget is NOT visible!");
        });
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
