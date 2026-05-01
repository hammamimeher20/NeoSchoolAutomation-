package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ClassPage {

    WebDriver driver;
    WebDriverWait wait;

    public ClassPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    
    private final By BouttonNewClass  = By.xpath("//button[contains(text(),'New Classes')]");
    private final By ChampName        = By.id("name");
    private final By ChampLevel       = By.id("level");
    private final By ListeSuggestions = By.xpath("//div[@role='option']");
    private final By BouttonCreate    = By.xpath("//button[contains(text(),'Create')]");
    private final By MessageCreated   = By.xpath("//*[contains(text(),'Created')]");
    private final By MessageErreur    = By.xpath("//*[contains(@class,'error') or contains(@class,'invalid')]");

    
    public void cliquerSurNewClass() {
        wait.until(ExpectedConditions.elementToBeClickable(BouttonNewClass)).click();
    }

    
    public void entrerNom(String valeur) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ChampName)).sendKeys(valeur);
    }

  
    public void selectionnerNiveau(String niveau) {
        wait.until(ExpectedConditions.elementToBeClickable(ChampLevel)).click();
      
        List<WebElement> suggestions = wait.until(
            ExpectedConditions.numberOfElementsToBeMoreThan(ListeSuggestions, 0)
        );
        for (WebElement suggestion : suggestions) {
            if (suggestion.getText().contains(niveau)) {
                suggestion.click();
                break;
            }
        }
    }

    
    public void cliquerSurCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(BouttonCreate)).click();
    }

    
    public boolean isMessageErreurAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MessageErreur)).isDisplayed();
    }

    
    public boolean isMessageCreatedAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MessageCreated)).isDisplayed();
    }
}
