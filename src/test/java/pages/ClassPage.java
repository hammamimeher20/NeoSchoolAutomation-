package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClassPage {

    WebDriver driver;
    WebDriverWait wait;

    public ClassPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
    }

    private final By BouttonNewClass =
            By.xpath("//a[contains(@href,'academic-classes/create')]");

    private final By ChampLevel =
            By.id("data.level_id");

    private final By ChampName = By.xpath(
    	    "//input[@type='text' and not(@disabled) and not(@readonly)]"
    	);

    private final By BouttonCreate =
    	    By.xpath("//button[.//span[normalize-space()='Create']]");

    private final By MessageCreated =
            By.xpath(
                    "//*[contains(text(),'success') "
                            + "or contains(text(),'Created') "
                            + "or contains(@class,'success')]"
            );

    private final By MessageErreur =
            By.xpath(
                    "//*[contains(@class,'fi-fo-field-wrp-error') "
                            + "or contains(@class,'text-danger') "
                            + "or contains(@class,'validation')]"
            );

    private final By MessageCourseErreur =
            By.xpath(
                    "//*[contains(text(),'No courses linked')]"
            );

    public void cliquerSurNewClass() {

        // fermer sidebar overlay si présente
        try {
            WebElement overlay = driver.findElement(
                By.cssSelector(".fi-sidebar-close-overlay"));
            if (overlay.isDisplayed()) {
                ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", overlay);
            }
        } catch (Exception ignored) {}

        WebElement btn = wait.until(
            ExpectedConditions.presenceOfElementLocated(BouttonNewClass));
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", btn);
    }

    public void entrerNom(String valeur) {
        WebElement champ = wait.until(
                ExpectedConditions.elementToBeClickable(ChampName));
            champ.click();
            champ.clear();
            champ.sendKeys(valeur);
            System.out.println("VALEUR DANS CHAMP: " + champ.getAttribute("value"));
        }

    public void selectionnerNiveau(String niveau) {

        WebElement select = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        ChampLevel
                )
        );

        Select dropdown = new Select(select);

        dropdown.selectByVisibleText(niveau);
    }

    

    	public void cliquerSurCreate() {
    	    WebElement btn = wait.until(
    	        ExpectedConditions.elementToBeClickable(BouttonCreate));
    	    ((JavascriptExecutor) driver)
    	        .executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
    	    ((JavascriptExecutor) driver)
    	        .executeScript("arguments[0].click();", btn);
    	}

    public boolean isMessageErreurAffiche() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MessageErreur
                    )
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    public boolean isCourseErrorDisplayed() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MessageCourseErreur
                    )
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    public boolean isMessageCreatedAffiche() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MessageCreated
                    )
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}