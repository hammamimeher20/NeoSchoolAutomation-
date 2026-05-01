 package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class TermPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public TermPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private final By bouttonNewTerm   = By.xpath("//a[contains(@href,'terms/create')]");
    private final By champName        = By.id("data.name");
    private final By champDescription = By.xpath("//textarea[contains(@x-model,'state')]");
    private final By bouttonCreate    = By.xpath("//button[@type='submit' and contains(@class,'fi-ac-btn-action')]");
    private final By messageCreated   = By.xpath("//*[contains(text(),'Created')]");

    public void cliquerSurNewTerm() {
        wait.until(ExpectedConditions.elementToBeClickable(bouttonNewTerm)).click();
    }

    public void entrerNom(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champName));
        champ.clear();
        champ.sendKeys(valeur);
    }

    public void entrerDescription(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champDescription));
        champ.clear();
        champ.sendKeys(valeur);
    }

    
    private void selectionnerDate(String inputId, String date) {
        String[] parts = date.split("/");
        String jour  = String.valueOf(Integer.parseInt(parts[0]));
        String mois  = String.valueOf(Integer.parseInt(parts[1]) - 1);
        String annee = parts[2];

        By boutonOuvrir = By.xpath(
            "//input[@id='" + inputId + "']/ancestor::button"
        );
        wait.until(ExpectedConditions.elementToBeClickable(boutonOuvrir)).click();

        By panel = By.xpath(
            "//div[contains(@class,'fi-fo-date-time-picker-panel') and not(contains(@style,'display: none'))]"
        );
        wait.until(ExpectedConditions.visibilityOfElementLocated(panel));

        By selectMois = By.xpath(
            "//div[contains(@class,'fi-fo-date-time-picker-panel') and not(contains(@style,'display: none'))]" +
            "//select[contains(@x-model,'focusedMonth')]"
        );
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(selectMois)))
            .selectByValue(mois);

        By inputAnnee = By.xpath(
            "//div[contains(@class,'fi-fo-date-time-picker-panel') and not(contains(@style,'display: none'))]" +
            "//input[@type='number' and contains(@inputmode,'numeric')]"
        );
        WebElement anneeField = wait.until(ExpectedConditions.visibilityOfElementLocated(inputAnnee));
        anneeField.clear();
        anneeField.sendKeys(annee);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", anneeField
        );
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        By dayLocator = By.xpath(
            "//div[contains(@class,'fi-fo-date-time-picker-panel') and not(contains(@style,'display: none'))]" +
            "//div[@role='grid']//div[normalize-space()='" + jour + "' and not(contains(@class,'opacity'))]"
        );
        wait.until(ExpectedConditions.elementToBeClickable(dayLocator)).click();
    }
    public void entrerStartsAt(String date) {
        selectionnerDate("data.starts_at", date);
    }

    public void entrerEndsAt(String date) {
        selectionnerDate("data.ends_at", date);
    }

    public void cliquerSurCreate() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(bouttonCreate));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public boolean isMessageCreatedAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageCreated)).isDisplayed();
    }
}