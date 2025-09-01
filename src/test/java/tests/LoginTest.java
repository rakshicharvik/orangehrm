package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import Utils.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)  // ✅ Attach listener here once

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPageIsDisplayed() {
        LoginPage loginPage = new LoginPage(driver);   // ✅ should work
        Assert.assertTrue(loginPage.isAtLoginPage(), "Login page is NOT displayed!");
        System.out.println("✅ Expected Result: Login Page is displayed.");
    }

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = loginPage.login("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isAtDashboard(), "Dashboard is NOT displayed after login!");
        System.out.println("✅ Expected Result: User logged in successfully and Dashboard is displayed.");
    }

    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        String errorMessage = loginPage.loginInvalidUser("wrongUser", "wrongPass");
        Assert.assertEquals(errorMessage, "Invalid credentials", "Error message mismatch!");
        System.out.println("✅ Expected Result: Invalid login shows 'Invalid credentials' message.");
    }
}
