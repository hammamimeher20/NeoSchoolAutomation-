package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
import java.util.List;
 
public class LevelPage {
 
    WebDriver driver;
    WebDriverWait wait;
 
    public LevelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
 
    private final By boutonNewLevel = By.xpath("//a[contains(@href,'levels/create')]");
    private final By champName      = By.id("data.name");
    private final By boutonCreate   = By.xpath("//button[contains(@class,'fi-ac-btn-action')]");
    private final By messageCreated = By.xpath("//*[contains(text(),'Created')]");
 
    // FIX : Filament n'utilise pas les classes "error"/"invalid" standards
    // Il utilise ses propres classes : fi-fo-field-error-message, fi-fo-field-wrp-has-errors
    // ou marque le champ avec aria-invalid="true"
    // → locator combiné qui couvre les 3 cas
    private final By messageErreur = By.xpath(
        "//*[contains(@class,'fi-fo-field-error-message')" +
        " or contains(@class,'fi-fo-field-wrp-has-errors')" +
        " or contains(@class,'fi-no-danger')" +
        " or @aria-invalid='true']"
    );
 
    public void fermerPopupSiAffiche() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'fi-modal')]")));
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'fi-modal')]")));
        } catch (Exception ignored) {}
    }
 
    public void cliquerSurNewLevel() {
        wait.until(ExpectedConditions.elementToBeClickable(boutonNewLevel)).click();
    }
 
    public void entrerNom(String valeur) {
        WebElement champ = wait.until(
            ExpectedConditions.visibilityOfElementLocated(champName));
        champ.clear();
        champ.sendKeys(valeur);
    }
 
    public void cliquerSurCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(boutonCreate)).click();
    }
 
    // FIX : scan de tous les éléments visibles pour trouver le message d'erreur
    // quelle que soit la classe Filament utilisée
    public boolean isMessageErreurAffiche() {
        try {
            // 1er essai : locator Filament standard
            new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(messageErreur));
            return true;
        } catch (Exception ignored) {}
 
        // 2e essai : champ marqué aria-invalid
        try {
            List<WebElement> invalids = driver.findElements(
                By.cssSelector("[aria-invalid='true'], [aria-describedby*='error']"));
            if (!invalids.isEmpty()) return true;
        } catch (Exception ignored) {}
 
        // 3e essai : toast de type danger/warning visible
        try {
            List<WebElement> toasts = driver.findElements(
                By.xpath("//*[contains(@class,'fi-no-danger') " +
                         "or contains(@class,'fi-alert-danger')]"));
            for (WebElement t : toasts) {
                if (t.isDisplayed()) return true;
            }
        } catch (Exception ignored) {}
 
        return false;
    }
 
    public boolean isMessageCreatedAffiche() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                messageCreated)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
 