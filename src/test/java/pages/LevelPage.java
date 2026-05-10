package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LevelPage {

    WebDriver driver;
    WebDriverWait wait;

    public LevelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    
    private final By BouttonNewLevel = By.xpath("//a[contains(@href,'levels/create')]");
    private final By ChampName     = By.id("data.name");
    private final By BouttonCreate = By.xpath("//button[contains(@class,'fi-ac-btn-action')]");
    private final By MessageCreated  = By.xpath("//*[contains(text(),'Created')]");
    private final By MessageErreur   = By.xpath("//*[contains(@class,'error') or contains(@class,'invalid')]");
    
    public void fermerPopupSiAffiche() {
        try {
            Thread.sleep(2000);
            driver.findElement(By.tagName("body")).sendKeys(
                org.openqa.selenium.Keys.ESCAPE
            );
            Thread.sleep(500);
            System.out.println("Popup fermé avec Escape ✅");
        } catch (Exception e) {
            System.out.println("Popup non affiché");
        }
    }

   
    public void cliquerSurNewLevel() {
        wait.until(ExpectedConditions.elementToBeClickable(BouttonNewLevel)).click();
    }

    
    public void entrerNom(String valeur) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ChampName)).sendKeys(valeur);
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
