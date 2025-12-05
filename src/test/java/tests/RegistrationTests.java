
package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

@Listeners(listeners.TestListener.class)
public class RegistrationTests extends TestBase {

    @Test
    public void invalidPasswordPolicyMessage_shouldShowMismatchAlert() {
        HomePage home = new HomePage(driver);
        RegisterPage register = home.goToRegister();

        register.fillForm(
                "shorookmohamed@outlook.com",
                "Shorook", "Soliman",
                "Password123", "Password23" // mismatched
        );

        String alertText = register.getPasswordMismatchAlert();
        System.out.println("Alert message: " + alertText);

        Assert.assertEquals(alertText, "Passwords do not match",
                "Alert message does not match expected text!");
    }
}
