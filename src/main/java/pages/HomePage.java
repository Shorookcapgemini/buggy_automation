
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By linkRegister = By.linkText("Register");
    private final By loginInput = By.cssSelector("input[placeholder='Login']");
    private final By passwordInput = By.cssSelector("input[name='password']");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By navbarBrandBuggyRating = By.xpath("//a[@class='navbar-brand' and text()='Buggy Rating']");
    private final By overallImg = By.cssSelector("img[src='/img/overall.jpg']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage goToRegister() {
        click(linkRegister);
        return new RegisterPage(driver);
    }

    public HomePage login(String username, String password) {
        type(loginInput, username);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public ModelsPage openBuggyRating() {
        click(navbarBrandBuggyRating);
        return new ModelsPage(driver);
    }

    public OverallPage openOverall() {
        click(overallImg);
        return new OverallPage(driver);
    }
}
