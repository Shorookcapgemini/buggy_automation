
package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ModelsPage;

@Listeners(listeners.TestListener.class)
public class VoteTests extends TestBase {

    @Test
    public void canVoteForDiabloWithComment() {
        HomePage home = new HomePage(driver);
        home.login("shorookmohamed@outlook.com", "Shorook123@");

        ModelsPage models = home.openBuggyRating();
        models.openDiabloModel()
              .addComment("amazing")
              .submitVote();

        // Add asserts if the page shows a success message (optional)
        // e.g., Assert.assertTrue(models.isVoteSuccessMessageVisible());
    }
}
