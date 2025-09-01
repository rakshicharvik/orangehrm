package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.BasePage;
import pages.LoginPage;
import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class LogoutTest extends BaseTest {
	WebDriver driver;
	LoginPage loginpage;
	BasePage basepage;
  @BeforeMethod
  public void setup() {
	  WebDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   loginpage=new LoginPage(driver);
	   basepage=new BasePage(driver);
  }
  @Test
	  public void verifylogoutfunctionality() throws InterruptedException {
		  loginpage.enterUsername("Admin");
		  loginpage.enterPassword("admin123");
		  loginpage.clickLogin();
		  Thread.sleep(1000);
		  basepage.clickuserprofile();
		  basepage.clicklogout();
		  Thread.sleep(2000);
		  boolean isBackToLogin=loginpage.isAtLoginPage();
		  Assert.assertTrue(isBackToLogin, "Logout is failed User is not Redirected to Login page");
		  
		  }
  @AfterMethod
  public void tearDown() {
      driver.quit();
  }
	
  }
 
 
