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

    // ================= LOCATORS =================

    private final By BouttonNewClass =
            By.xpath("//a[contains(@href,'academic-classes/create')]");

    private final By ChampLevel =
            By.id("data.level_id");

    // LOCATOR STABLE
    private final By ChampName =
            By.id("data.name");

    private final By BouttonCreate =
            By.xpath("//button[.//span[contains(text(),'Create')]]");

    // TOAST SUCCESS
    private final By MessageCreated =
            By.xpath("//*[contains(text(),'Created')]");

    private final By MessageErreur =
            By.xpath(
                    "//*[contains(@class,'error') "
                            + "or contains(@class,'danger') "
                            + "or contains(@class,'validation')]"
            );

    // ================= ACTIONS =================

    public void cliquerSurNewClass() {

        try {

            WebElement overlay = driver.findElement(
                    By.cssSelector(".fi-sidebar-close-overlay"));

            if (overlay.isDisplayed()) {

                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", overlay);
            }

        } catch (Exception ignored) {}

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        BouttonNewClass
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);

        System.out.println("Bouton New Class cliqué");
    }

    public void entrerNom(String valeur) {

        WebElement champ = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        ChampName
                )
        );

        champ.clear();

        champ.sendKeys(valeur);

        System.out.println(
                "VALEUR DANS CHAMP: "
                        + champ.getAttribute("value")
        );
    }

    public void selectionnerNiveau(String niveau) {

        WebElement select = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        ChampLevel
                )
        );

        Select dropdown = new Select(select);

        dropdown.selectByVisibleText(niveau);

        // IMPORTANT POUR LIVEWIRE
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new Event('change'))",
                select
        );

        System.out.println("Niveau sélectionné : " + niveau);
    }

    public void cliquerSurCreate() {

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        BouttonCreate
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        btn
                );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);

        System.out.println("Bouton Create cliqué");
    }

    // ================= VALIDATIONS =================

    public boolean isMessageCreatedAffiche() {

        try {

            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MessageCreated
                    )
            );

            System.out.println(
                    "MESSAGE TROUVÉ : "
                            + message.getText()
            );

            return message.isDisplayed();

        } catch (Exception e) {

            System.out.println("Toast Created introuvable");

            return false;
        }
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
    
}