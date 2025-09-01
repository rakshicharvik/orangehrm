package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
	By UserProfile=By.xpath("//p[@class='oxd-userdropdown-name']");
	By LogoutButton=By.xpath("//a[text()='Logout']");


    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait  = new WebDriverWait(driver, Duration.ofSeconds(12));
        PageFactory.initElements(driver, this);
    }
   
	public void clickuserprofile() {
		driver.findElement(UserProfile).click();
	}
	public void clicklogout() {
		driver.findElement(LogoutButton).click();
	}
    // Wait until element is visible
    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Type into input field
    protected void type(By locator, String text) {
        WebElement e = waitVisible(locator);
        e.clear();
        e.sendKeys(text);
    }

    // Click an element
    protected void click(By locator) {
        waitClickable(locator).click();
    }

    // Check if element is visible
    protected boolean isVisible(By locator) {
        try {
            return waitVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
	public void clickuserprofile1() {
		driver.findElement(UserProfile).click();
	}
	public void clicklogout1() {
		driver.findElement(LogoutButton).click();
	}
	

}

