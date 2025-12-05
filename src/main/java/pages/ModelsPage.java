
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ModelsPage extends BasePage {
    private final By diabloImg = By.cssSelector("img[title='Diablo']");
    private final By commentInput = By.id("comment");
    private final By voteButton = By.xpath("//button[@class='btn btn-success']");

    public ModelsPage(WebDriver driver) { super(driver); }

    public ModelsPage openDiabloModel() {
        click(diabloImg);
        return this;
    }

    public ModelsPage addComment(String comment) {
        type(commentInput, comment);
        return this;
    }

    public void submitVote() {
        click(voteButton);
    }
}
