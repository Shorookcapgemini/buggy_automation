
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class OverallPage extends BasePage {
    private final By rankHeader = By.xpath("//a[normalize-space()='Rank']");
    private final By rankCells = By.xpath("//table//tr/td[4]");

    public OverallPage(WebDriver driver) { super(driver); }

    public OverallPage sortByRank() {
        click(rankHeader);
        return this;
    }

    public List<Integer> getRanks() {
        List<WebElement> els = driver.findElements(rankCells);
        List<Integer> ranks = new ArrayList<>();
        for (WebElement el : els) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                try {
                    ranks.add(Integer.parseInt(text));
                } catch (NumberFormatException ignored) {
                    // Skip non-numeric rows/headers if any
                }
            }
        }
        return ranks;
    }
}
