 package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.TermPage;

public class TC03_CreerTrimestre extends BaseTest {

    @Test
    public void TC03_creerTrimestre() {
        LoginPage loginPage       = new LoginPage(driver);
        DashboardPage dashboard   = new DashboardPage(driver);
        TermPage termPage         = new TermPage(driver);

        test = extent.createTest("TC03 - Créer un trimestre");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Cliquer sur le menu Terms");
        dashboard.cliquerSurTerms();

        test.info("Cliquer sur New Terms");
        termPage.cliquerSurNewTerm();

        test.info("Saisir le nom : Premier Trimestre");
        termPage.entrerNom("Premier Trimestre");

        test.info("Saisir la description");
        termPage.entrerDescription("Premier trimestre de l'année académique 2027/2028");

        test.info("Saisir Starts at : 15/09/2026");
        termPage.entrerStartsAt("15/09/2026");

        test.info("Saisir Ends at : 15/12/2026");
        termPage.entrerEndsAt("15/12/2026");

        test.info("Cliquer sur Create");
        termPage.cliquerSurCreate();

        test.info("Vérifier le message Created");
        Assert.assertTrue(termPage.isMessageCreatedAffiche(),
                "Le message 'Created' doit s'afficher");
    }
}