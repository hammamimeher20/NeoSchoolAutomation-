package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StudentPage {

    WebDriver driver;
    WebDriverWait wait;

    public StudentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private final By bouttonNewStudent   = By.xpath("//a[contains(@href,'students/create')]");
    private final By champPrenom         = By.id("data.first_name");
    private final By champNom            = By.id("data.last_name");
    private final By champDateNaissance  = By.cssSelector("input[type='date']");
    private final By champGender         = By.id("data.gender");
    private final By champAdmission      = By.id("data.admission_number");
    private final By champPhoto          = By.cssSelector("input[type='file']");
    private final By bouttonCreate       = By.xpath("//button[contains(@class,'fi-ac-btn-action')]");
    private final By messageCreated      = By.xpath("//*[contains(text(),'Created')]");

    public void cliquerSurNewStudent() {
        wait.until(ExpectedConditions.elementToBeClickable(bouttonNewStudent)).click();
    }

    public void entrerPrenom(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champPrenom));
        champ.clear();
        champ.sendKeys(valeur);
    }

    public void entrerNom(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champNom));
        champ.clear();
        champ.sendKeys(valeur);
    }

    public void entrerDateNaissance(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champDateNaissance));
        champ.sendKeys(valeur);
    }

    public void selectionnerGender(String valeur) {
        WebElement select = wait.until(ExpectedConditions.visibilityOfElementLocated(champGender));
        new Select(select).selectByVisibleText(valeur);
    }

    public void entrerAdmissionNumber(String valeur) {
        WebElement champ = wait.until(ExpectedConditions.visibilityOfElementLocated(champAdmission));
        champ.clear();
        champ.sendKeys(valeur);
    }

    public void uploaderPhoto(String cheminImage) {
        String cheminComplet = System.getProperty("user.dir") + "\\" + cheminImage.replace("/", "\\");
        System.out.println("Chemin image : " + cheminComplet);
        driver.findElement(champPhoto).sendKeys(cheminComplet);
    }
 // fermer le popup documentation s'il est affiché
    public void fermerPopupSiAffiche() {
        try {
            WebElement closeBtn = driver.findElement(
                By.xpath("//button[normalize-space(text())='Close']")
            );
            if (closeBtn.isDisplayed()) {
                closeBtn.click();
            }
        } catch (Exception e) {
            // popup pas affiché
        }
    }

    public void cliquerSurCreate() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(bouttonCreate));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public boolean isMessageCreatedAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageCreated)).isDisplayed();
    }
}