package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardPage extends BasePage {

    private By dashboardHeader1 = By.xpath("//h6[text()='Dashboard']");

    private By quickLaunch = By.xpath("//p[text()='Quick Launch']");
    private By assignLeave = By.xpath("//p[text()='Assign Leave']");
    private By leaveList = By.xpath("//p[text()='Leave List']");
    private By timesheet = By.xpath("//p[text()='Timesheets']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardHeader;

    public boolean isAtDashboard() {
        try {
            return waitVisible(dashboardHeader1).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isQuickLaunchVisible() { return isVisible(quickLaunch); }
    public boolean isAssignLeaveVisible() { return isVisible(assignLeave); }
    public boolean isLeaveListVisible() { return isVisible(leaveList); }
    public boolean isTimesheetVisible() { return isVisible(timesheet); }

    // Collects all widget statuses in one place
    public Map<String, Boolean> getAllWidgetsStatus() {
        Map<String, Boolean> widgets = new LinkedHashMap<>();
        widgets.put("Quick Launch", isQuickLaunchVisible());
        widgets.put("Assign Leave", isAssignLeaveVisible());
        widgets.put("Leave List", isLeaveListVisible());
        widgets.put("Timesheets", isTimesheetVisible());
        return widgets;
    }

    // Optional - navigation methods
    public void clickAssignLeave() { click(assignLeave); }
    public void clickLeaveList() { click(leaveList); }
    public void clickTimesheet() { click(timesheet); }
}
