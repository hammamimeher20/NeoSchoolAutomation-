package pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
import java.util.List;
 
public class AcademicYearPage {
 
    WebDriver driver;
    WebDriverWait wait;
 
    public AcademicYearPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
 
    private final By bouttonNewAcademicYear =
        By.xpath("//a[contains(@href,'academic-years/create')]");
    private final By champDetails =
        By.xpath("//textarea[contains(@x-model,'state')]");
    private final By champStartDate = By.id("data.starts_at");
    private final By champEndDate   = By.id("data.ends_at");
    private final By toggleImportData =
        By.xpath("//button[@role='switch']");
    private final By bouttonCreate =
        By.xpath("//button[@type='submit' and contains(@class,'fi-ac-btn-action')]");
    private final By messageSucces =
        By.xpath("//*[contains(text(),'Academic Year has been created successfully')]");
 
    public void cliquerSurNewAcademicYear() {
        wait.until(ExpectedConditions.elementToBeClickable(bouttonNewAcademicYear)).click();
    }
 
    public void entrerAnneeAcademique(String valeur) {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("div.choices__inner"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("div[data-value='" + valeur + "']"))).click();
    }
 
    public void entrerDetails(String valeur) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(champDetails)).sendKeys(valeur);
    }
 
    public String getStartDate() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            champStartDate)).getAttribute("value");
    }
 
    public String getEndDate() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            champEndDate)).getAttribute("value");
    }
 
    public void desactiverImportData() {
        WebElement toggle = wait.until(
            ExpectedConditions.visibilityOfElementLocated(toggleImportData));
        if ("true".equals(toggle.getAttribute("aria-checked"))) {
            toggle.click();
        }
    }
 
    public void cliquerSurCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(bouttonCreate)).click();
    }
 
    public boolean isMessageSuccesAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            messageSucces)).isDisplayed();
    }
 
    public void confirmer() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//span[normalize-space(text())='Confirm']]")
        )).click();
    }
 
    public boolean isAnneeSwitchee() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Academic Year Switched Successfully')]")
        )).isDisplayed();
    }
 
    public void setAcademicYearAsCurrent(String annee) {
        try {
            // FIX : cliquer le bouton d'actions de la ligne
            WebElement actionButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//tr[td[contains(normalize-space(),'" + annee + "')]]//button")
                )
            );
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", actionButton);
            System.out.println("Menu actions ouvert pour : " + annee);
 
            // FIX : attendre qu'un élément VISIBLE contenant "Set as Current" apparaisse
            // Sans contrainte de classe parente (fi-dropdown-list n'existe pas dans ce DOM)
            WebElement currentBtn = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> {
                    List<WebElement> els = d.findElements(
                        By.xpath("//*[contains(normalize-space(),'Set as Current')]")
                    );
                    for (WebElement el : els) {
                        if (el.isDisplayed()) return el;
                    }
                    return null;
                });
 
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", currentBtn);
            System.out.println("Option Set as Current cliquée");
 
            // bouton Confirm dans le modal
            WebElement confirm = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='Confirm' " +
                             "or .//span[normalize-space()='Confirm']]")
                ));
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", confirm);
            System.out.println("Confirmation cliquée");
 
            // attendre fermeture modal + stabilisation page
            new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//button[normalize-space()='Confirm' " +
                             "or .//span[normalize-space()='Confirm']]")
                ));
 
            wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
 
        } catch (Exception e) {
            System.out.println("setAcademicYearAsCurrent : " + e.getMessage());
        }
    }
}