
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By username = By.id("username");
    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By password = By.id("password");
    private final By confirmPassword = By.id("confirmPassword");

    // The alert element under confirm password (adjust if DOM changes)
    private final By pwdMismatchAlert = By.xpath("/html/body/my-app/div/main/my-register/div/div/form/div[5]/div");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage fillForm(String user, String fName, String lName, String pwd, String confirmPwd) {
        type(username, user);
        type(firstName, fName);
        type(lastName, lName);
        type(password, pwd);
        type(confirmPassword, confirmPwd);
        return this;
    }

    public String getPasswordMismatchAlert() {
        return getText(pwdMismatchAlert);
    }
}
