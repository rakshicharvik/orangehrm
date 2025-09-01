package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddUserPage extends BasePage {

    @FindBy(id = "menu_admin_viewAdminModule")
    private WebElement adminTab;

    @FindBy(id = "btnAdd")
    private WebElement addBtn;

    @FindBy(id = "systemUser_employeeName_empName")
    private WebElement empName;

    @FindBy(id = "systemUser_userName")
    private WebElement userName;

    @FindBy(id = "systemUser_password")
    private WebElement password;

    @FindBy(id = "systemUser_confirmPassword")
    private WebElement confirmPassword;

    @FindBy(id = "btnSave")
    private WebElement saveBtn;

    public AddUserPage(WebDriver driver) {
        super(driver);
    }

    public void addUser(String emp, String uname, String pass) {
        adminTab.click();
        addBtn.click();
        empName.sendKeys(emp);
        userName.sendKeys(uname);
        password.sendKeys(pass);
        confirmPassword.sendKeys(pass);
        saveBtn.click();
    }
}
