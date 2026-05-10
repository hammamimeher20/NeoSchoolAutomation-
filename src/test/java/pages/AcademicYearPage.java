 package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AcademicYearPage {

    WebDriver driver;
    WebDriverWait wait;

    public AcademicYearPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    
    private final By bouttonNewAcademicYear = By.xpath("//a[contains(@href,'academic-years/create')]");

   
    private final By champAnnee = By.id("data.name");

    
    private final By champDetails = By.xpath("//textarea[contains(@x-model,'state')]");

    
    private final By champStartDate = By.id("data.starts_at");

   
    private final By champEndDate = By.id("data.ends_at");

    
    private final By toggleImportData = By.xpath("//button[@role='switch']");

    
    private final By bouttonCreate = By.xpath("//button[@type='submit' and contains(@class,'fi-ac-btn-action')]");

    
    private final By messageSucces = By.xpath("//*[contains(text(),'Academic Year has been created successfully')]");

    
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
        return wait.until(ExpectedConditions.visibilityOfElementLocated(champStartDate)).getAttribute("value");
    }

    
    public String getEndDate() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(champEndDate)).getAttribute("value");
    }

    
    public void desactiverImportData() {
        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(toggleImportData));
        if ("true".equals(toggle.getAttribute("aria-checked"))) {
            toggle.click();
        }
    }

   
    public void cliquerSurCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(bouttonCreate)).click();
    }

    
    public boolean isMessageSuccesAffiche() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(messageSucces)).isDisplayed();
    }
 

    private final By bouttonSetAsCurrent = By.xpath(
        "//span[contains(text(),'Set as Current')]/ancestor::button"
    );
    private final By bouttonConfirm = By.xpath(
        "//button[normalize-space(text())='Confirm']"
    );
    private final By banniereCourante = By.xpath(
        "//p[contains(text(),'Academic Year Switched Successfully')]"
    );

    // cliquer sur Set as Current pour une année spécifique
    public void cliquerSetAsCurrent(String annee) {
        // chercher la ligne qui contient l'année
        By bouton = By.xpath(
            "//tr[.//div[contains(@class,'fi-ta-text') and .//span[normalize-space()='" + annee + "']]]" +
            "//span[contains(text(),'Set as Current')]/ancestor::button"
        );

        try {
            driver.findElement(bouton);
            wait.until(ExpectedConditions.elementToBeClickable(bouton)).click();
        } catch (Exception e) {
            // déjà courante
            System.out.println(annee + " est déjà l'année courante");
        }
    }
 
    public void cliquerSetAsCurrentForce(String annee) {
        By bouton = By.xpath(
            "//tr[.//span[normalize-space()='" + annee + "']]" +
            "//span[contains(text(),'Set as Current')]/ancestor::button"
        );
        wait.until(ExpectedConditions.elementToBeClickable(bouton)).click();
    }
 
    public void confirmerSiModalAffiche() {
        try {
            WebElement btnConfirm = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[normalize-space(text())='Confirm']")
            ));
            btnConfirm.click();
        } catch (Exception e) {
            // modal pas affiché car année déjà courante
            System.out.println("Modal non affiché - année déjà courante");
        }
    }
    public void confirmer() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//span[normalize-space(text())='Confirm']]")
        )).click();
    
    }
    
    public boolean isAnneeSwitchee() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(banniereCourante)).isDisplayed();
    }
   
    
    public void setAcademicYearAsCurrent(String annee) {

        By bouton = By.xpath(
            "//tr[.//span[normalize-space()='" + annee + "']]" +
            "//span[contains(text(),'Set as Current')]/ancestor::button"
        );

        try {
            WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(bouton));
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);
        } catch (Exception e) {
            System.out.println(annee + " déjà courante ou bouton absent");
        }

        // ← TOUJOURS fermer le modal s'il est ouvert
        try {
            WebElement confirm = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space(text())='Confirm']")));
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", confirm);

            // attendre fermeture modal
            new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//button[normalize-space(text())='Confirm']")));
        } catch (Exception e) {
            System.out.println("Modal non affiché");
        }

        // attendre stabilisation page
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }
    
}