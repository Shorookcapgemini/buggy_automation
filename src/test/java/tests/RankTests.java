
package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.OverallPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Listeners(listeners.TestListener.class)
public class RankTests extends TestBase {

    @Test
    public void rankColumn_shouldSortAscending() {
        HomePage home = new HomePage(driver);
        OverallPage overall = home.openOverall();
        overall.sortByRank();

        List<Integer> ranks = overall.getRanks();
        List<Integer> sorted = new ArrayList<>(ranks);
        Collections.sort(sorted);

        Assert.assertEquals(ranks, sorted, "Ranks are not sorted correctly!");
    }
}
