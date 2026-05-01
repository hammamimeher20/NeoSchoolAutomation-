 package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators réels inspectés
    private final By champSchoolCode = By.id("data.school_code");
    private final By champEmail      = By.id("data.email");
    private final By champMotDePasse = By.id("data.password");
    private final By boutonLogin     = By.xpath("//button[normalize-space()='Sign in']");
    private final By titreDashboard  = By.xpath("//h1[contains(@class,'fi-header-heading') and contains(text(),'Admin Dashboard')]");

    private WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitForClickability(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Vérifications page login
    public boolean isSchoolCodeAffiche() {
        return waitForVisibility(champSchoolCode).isDisplayed();
    }

    public boolean isEmailAffiche() {
        return waitForVisibility(champEmail).isDisplayed();
    }

    public boolean isMotDePasseAffiche() {
        return waitForVisibility(champMotDePasse).isDisplayed();
    }

    public boolean isBoutonLoginAffiche() {
        return waitForVisibility(boutonLogin).isDisplayed();
    }

    // Actions
    public void entrerSchoolCode(String valeur) {
        WebElement e = waitForVisibility(champSchoolCode);
        e.clear();
        e.sendKeys(valeur);
    }

    public void entrerEmail(String valeur) {
        WebElement e = waitForVisibility(champEmail);
        e.clear();
        e.sendKeys(valeur);
    }

    public void entrerMotDePasse(String valeur) {
        WebElement e = waitForVisibility(champMotDePasse);
        e.clear();
        e.sendKeys(valeur);
    }

    public void cliquerSurLogin() {
        waitForClickability(boutonLogin).click();
    }

    // Méthode métier complète
    public void seConnecter(String schoolCode, String email, String motDePasse) {
        entrerSchoolCode(schoolCode);
        entrerEmail(email);
        entrerMotDePasse(motDePasse);
        cliquerSurLogin();
        // attendre le titre Admin Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(titreDashboard));
    }
}