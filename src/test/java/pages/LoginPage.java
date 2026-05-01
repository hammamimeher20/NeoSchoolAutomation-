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

    // Locators
    private final By schoolCode = By.id("data.school_code");
    private final By email      = By.id("data.email");
    private final By password   = By.id("data.password");
    private final By btnLogin   = By.xpath("//button[normalize-space()='Sign in']");

    // Utils waits
    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Actions
    public void enterSchoolCode(String value) {
        WebElement e = waitVisible(schoolCode);
        e.clear();
        e.sendKeys(value);
    }

    public void enterEmail(String value) {
        WebElement e = waitVisible(email);
        e.clear();
        e.sendKeys(value);
    }

    public void enterPassword(String value) {
        WebElement e = waitVisible(password);
        e.clear();
        e.sendKeys(value);
    }

    public void clickLogin() {
        waitClickable(btnLogin).click();
        System.out.println("✅ Bouton login cliqué");
    }

    // 🔥 Méthode métier complète
    public void seConnecter(String code, String mail, String pass) {
        enterSchoolCode(code);
        enterEmail(mail);
        enterPassword(pass);
        clickLogin();

        // 🔥 attendre redirection (important)
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        System.out.println("✅ Connexion réussie");
    }
}