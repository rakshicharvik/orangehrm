package tests;
 
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
 
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class Smoketest extends BaseTest {
 
    WebDriver driver;
    WebDriverWait wait;
    String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
 
    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(baseUrl);
    }
 
    @Test
    public void verifyTitleAndCopyright() {
        // ✅ Check Title from image alt attribute
        WebElement titleImg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("img[alt='company-branding']")));
        String titleAlt = titleImg.getAttribute("alt").trim();
        System.out.println("Title Alt Text: " + titleAlt);
        Assert.assertEquals(titleAlt, "company-branding", "Title alt text is incorrect!");
 
        // ✅ Check copyright text dynamically
        WebElement copyrightElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("p.orangehrm-copyright")));
        String copyrightText = copyrightElement.getText()
                .replace("\n", " ")
                .replaceAll("\\s+", " ")
                .trim();
 
        System.out.println("Actual Copyright: " + copyrightText);
 
        // ✅ Just ensure some copyright text exists
        Assert.assertFalse(copyrightText.isEmpty(), "Copyright text is missing!");
    }
 
    @AfterClass
    public void tearDown() {
        takeScreenshot("SmokeTest_Pass");
        if (driver != null) {
            driver.quit();
        }
    }
 
    // Utility for screenshots
    public void takeScreenshot(String testName) {
        try {
            File dir = new File("screenshots");
            if (!dir.exists()) {
                dir.mkdir();
            }
 
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String filePath = "screenshots/" + testName + "_" + timestamp + ".png";
 
            FileUtils.copyFile(srcFile, new File(filePath));
            System.out.println("Screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.out.println("Error while taking screenshot: " + e.getMessage());
        }
    }
}
 
 
