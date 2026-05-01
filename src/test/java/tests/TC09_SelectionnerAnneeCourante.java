package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.AcademicYearPage;
import pages.DashboardPage;
import pages.LoginPage;

import java.time.Duration;

public class TC09_SelectionnerAnneeCourante extends BaseTest {

    @Test
    public void TC09_selectionnerAnneeCourante() {
        LoginPage loginPage               = new LoginPage(driver);
        DashboardPage dashboard           = new DashboardPage(driver);
        AcademicYearPage academicYearPage = new AcademicYearPage(driver);
        WebDriverWait wait                = new WebDriverWait(driver, Duration.ofSeconds(15));

        test = extent.createTest("TC09 - Sélectionner une année académique courante");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Cliquer sur le menu Academic Years");
        dashboard.cliquerSurAcademicYears();

        // vérifier si 2026/2027 est déjà courante
        boolean dejaCourrante = !driver.findElements(
            By.xpath("//tr[.//span[normalize-space()='2026/2027']]//*[contains(text(),'Current Academic Year')]")
        ).isEmpty();

        if (dejaCourrante) {
            // déjà courante → TC09 passe directement
            test.info("2026/2027 est déjà l'année courante - TC09 validé");
        } else {
            // pas encore courante → cliquer Set as Current
            test.info("Cliquer sur Set as Current pour 2026/2027");
            academicYearPage.cliquerSetAsCurrentForce("2026/2027");

            test.info("Cliquer sur Confirm");
            academicYearPage.confirmer();

            test.info("Vérifier le message de succès");
            Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Switched Successfully') or contains(text(),'switched')]")
                )).isDisplayed()
            );
        }

        // dans les deux cas vérifier la bannière verte
        test.info("Vérifier la bannière 2026/2027");
        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@class,'font-bold') and contains(.,'2026/2027')]")
            )).isDisplayed(),
            "La bannière 2026/2027 doit être visible"
        );
    }
}