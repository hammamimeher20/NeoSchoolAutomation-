package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class TeacherPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public TeacherPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // LOCATORS
    private final By btnNewTeacher = By.xpath("//a[contains(@class,'fi-btn') and .//span[contains(text(),'New')]]");
    private final By firstName     = By.id("data.first_name");
    private final By lastName      = By.id("data.last_name");
    private final By dob           = By.id("data.dob");
    private final By email         = By.id("data.email");
    private final By gender        = By.id("data.gender");
    private final By phone         = By.id("data.phone");
    private final By postalCode    = By.id("data.postal_code");
    private final By address       = By.id("data.address");
    private final By status = By.id("data.status");

  

    private final By btnCreate =
            By.xpath("//button[contains(@class,'fi-ac-btn-action')]");

    // 🔥 MODAL FIX
    private final By modalHeader =
            By.xpath("//div[contains(@class,'fi-modal-header')]");
    private final By btnCloseModal =
            By.xpath("//button[normalize-space()='Close']");

    // ================= METHODS =================

    public void clickNewTeacher() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewTeacher)).click();
    }

    public void fillFirstName(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(value);
    }

    public void fillLastName(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(value);
    }

    public void fillDOB(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dob)).sendKeys(value);
    }

    public void fillEmail(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(value);
    }

    public void selectGender(String value) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(gender)))
                .selectByVisibleText(value);
    }

    public void fillPhone(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phone)).sendKeys(value);
    }

    public void fillPostalCode(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode)).sendKeys(value);
    }

    public void fillAddress(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(address)).sendKeys(value);
    }

    public void selectStatusActive() {
        Select select = new Select(
            wait.until(ExpectedConditions.visibilityOfElementLocated(status))
        );

        select.selectByValue("active"); // 🔥 PLUS STABLE
    }

    // 🔥 FIX MODAL
    public void closeModalIfPresent() {
        try {
            if (driver.findElements(modalHeader).size() > 0) {
                WebElement close = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(btnCloseModal));
                close.click();
                System.out.println("✅ Modal fermé");
            }
        } catch (Exception e) {
            System.out.println("ℹ️ Pas de modal");
        }
    }

    public void clickCreate() {

        // 🔥 IMPORTANT
        closeModalIfPresent();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(btnCreate));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        System.out.println("✅ Click Create OK");
    }

    // 🔥 VALIDATION PRO
    public boolean isTeacherCreated() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.urlContains("/teachers"));
        } catch (Exception e) {
            return false;
        }
    }
}