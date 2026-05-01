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

    
    private final By btnNewTeacher = By.xpath("//a[contains(@href,'teachers/create')]");
    private final By firstName     = By.id("data.first_name");
    private final By lastName      = By.id("data.last_name");
    private final By dob           = By.id("data.dob");
    private final By email         = By.id("data.email");
    private final By gender        = By.id("data.gender");
    private final By phone         = By.id("data.phone");
    private final By postalCode    = By.id("data.postal_code");
    private final By address       = By.id("data.address");

    
    private final By statusActive =
        By.xpath("//div[@id='data.status']//button[contains(.,'Active')]");

    private final By uploadPhoto   = By.cssSelector("input[type='file']");
    private final By btnCreate     = By.xpath("//button[contains(@class,'fi-ac-btn-action')]");

    
    private final By btnClosePopup = By.xpath("//button[normalize-space()='Close']");

    
    private final By successMessage =
        By.xpath("//div[contains(@class,'fi-notification') and contains(.,'Created')]");

   

    public void clickNewTeacher() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewTeacher)).click();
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

    public void fillEmail(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        e.clear();
        e.sendKeys(value);
    }

    public void selectGender(String value) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(gender)))
                .selectByVisibleText(value);
    }

    public void fillPhone(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(phone));
        e.clear();
        e.sendKeys(value);
    }

    public void fillPostalCode(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode));
        e.clear();
        e.sendKeys(value);
    }

    public void fillAddress(String value) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(address));
        e.clear();
        e.sendKeys(value);
    }

    
    public void selectStatusActive() {
        wait.until(ExpectedConditions.elementToBeClickable(statusActive)).click();
        System.out.println(" Status Active sélectionné");
    }

    public void uploadPhoto(String path) {
        wait.until(ExpectedConditions.presenceOfElementLocated(uploadPhoto))
                .sendKeys(path);
    }

    
    public void waitAndClosePopup() {
        try {
            WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.elementToBeClickable(btnClosePopup));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Popup non affiché");
        }
    }

    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(btnCreate)).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            WebElement msg = new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}