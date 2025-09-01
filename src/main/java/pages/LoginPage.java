package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Correct locators on OrangeHRM demo login page
    private By usernameInput = By.name("username");
    private By passwordInput = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By invalidCredsMessage = By.cssSelector("p.oxd-text.oxd-text--p.oxd-alert-content-text");
    private By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private By logo = By.cssSelector(".orangehrm-login-branding img");
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public boolean isLogoDisplayed() {
        WebElement logoElement = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
        return logoElement.isDisplayed();
    }
    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }
    public boolean isAtLoginPage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

     /** Convenience methods **/

    // Returns true if Dashboard header appears after login
    public boolean loginValidUser(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
        return isVisible(dashboardHeader);
    }

    // Returns the error text for invalid login
    public String loginInvalidUser(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
        if (isVisible(invalidCredsMessage)) {
            return driver.findElement(invalidCredsMessage).getText().trim();
        }
        return "";
    }

    // After login, return DashboardPage object
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new DashboardPage(driver);
    }
    public boolean isLogoDisplayed1() {
        return isVisible(logo);
    }
}
