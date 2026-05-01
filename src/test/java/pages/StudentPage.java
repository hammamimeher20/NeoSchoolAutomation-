package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class StudentPage {

    WebDriver driver;
    WebDriverWait wait;

    public StudentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ================= LOCATORS =================
    private final By studentsTitle = By.xpath("//h1[contains(.,'Students')]");
    private final By btnNewStudent = By.xpath("//a[contains(@class,'fi-btn') and .//span[contains(text(),'New')]]");

    private final By firstName = By.id("data.first_name");
    private final By lastName = By.id("data.last_name");
    private final By dob = By.cssSelector("input[type='date']");
    private final By gender = By.id("data.gender");
    private final By admission = By.id("data.admission_number");

    private final By btnCreate = By.xpath("//button[contains(@class,'fi-ac-btn-action')]");

    // 🔥 MODAL (PROBLÈME PRINCIPAL)
    private final By modalHeader = By.xpath("//div[contains(@class,'fi-modal-header')]");
    private final By btnCloseModal = By.xpath("//button[normalize-space()='Close']");

    // ================= METHODS =================

    public void waitForStudentsPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(studentsTitle));
    }

    public void clickNewStudent() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewStudent)).click();
    }

    public void fillFirstName(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        e.clear();
        e.sendKeys(value);
    }

    public void fillLastName(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(lastName));
        e.clear();
        e.sendKeys(value);
    }

    public void fillDOB(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dob)).sendKeys(value);
    }

    public void selectGender(String value) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(gender)))
                .selectByVisibleText(value);
    }

    public void fillAdmission(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(admission));
        e.clear();
        e.sendKeys(value);
    }

    // ================= FIX MODAL =================

    public void closeModalIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

            if (driver.findElements(modalHeader).size() > 0) {
                WebElement close = shortWait.until(
                        ExpectedConditions.elementToBeClickable(btnCloseModal)
                );
                close.click();
                System.out.println("✅ Modal fermé");
            }
        } catch (Exception e) {
            System.out.println("ℹ️ Pas de modal");
        }
    }

    // ================= ACTION =================

    public void clickCreate() {

        // 🔥 FIX CRITIQUE
        closeModalIfPresent();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(btnCreate));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        System.out.println("✅ Click Create OK");
    }

    // ================= VALIDATION =================

    public boolean isStudentCreated() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.urlContains("/students"));
        } catch (Exception e) {
            return false;
        }
    }
}