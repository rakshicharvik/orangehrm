package tests;
 
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class AddandSearchUserTest extends BaseTest {
 
    WebDriver driver;
    WebDriverWait wait;
    String baseUrl = "https://opensource-demo.orangehrmlive.com/";
    String newUsername = "testuser123";
    String employeeName = "Linda Anderson";
 
    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }
 
    @Test(priority = 1)
    public void loginTest() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
        Assert.assertTrue(driver.getPageSource().contains("Dashboard"));
        System.out.println("Login successful");
    }
 
    @Test(priority = 2)
    public void addUserTest() throws InterruptedException {
        driver.get(baseUrl + "web/index.php/admin/saveSystemUser");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Add User']")));
 
        driver.findElement(By.xpath("//label[text()='User Role']/../following-sibling::div")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']")).click();
 
        WebElement empInput = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
        empInput.sendKeys(employeeName);
        Thread.sleep(2000); // Allow suggestion to load
        empInput.sendKeys(Keys.ARROW_DOWN);
        empInput.sendKeys(Keys.ENTER);
 
        driver.findElement(By.xpath("//label[text()='Status']/../following-sibling::div")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Enabled']")).click();
 
        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input")).sendKeys(newUsername);
        driver.findElement(By.xpath("//label[text()='Password']/../following-sibling::div/input")).sendKeys("Test@1234");
        driver.findElement(By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input")).sendKeys("Test@1234");
 
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
        System.out.println("User added successfully");
    }
 
    @Test(priority = 3)
    public void searchExistingUserTest() throws InterruptedException {
        driver.get(baseUrl + "web/index.php/admin/viewSystemUsers");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='System Users']")));
 
        WebElement usernameField = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"));
        usernameField.clear();
        usernameField.sendKeys("Admin");
 
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);
 
        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@role='row']"));
        Assert.assertTrue(rows.size() > 0 && rows.get(0).getText().contains("Admin"));
        System.out.println("Existing user 'Admin' found");
    }
 
    @Test(priority = 4)
    public void invalidUserSearchTest() throws InterruptedException {
        driver.get(baseUrl + "web/index.php/admin/viewSystemUsers");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='System Users']")));
 
        WebElement usernameField = driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"));
        usernameField.clear();
        usernameField.sendKeys("usernotfound12345");
 
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);
 
        WebElement noRecords = driver.findElement(By.xpath("//span[text()='No Records Found']"));
        Assert.assertTrue(noRecords.isDisplayed());
        System.out.println("Invalid user search passed: 'No Records Found' displayed");
    }
 
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
 
 
 
