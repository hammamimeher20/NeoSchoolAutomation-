package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LevelPage;
import pages.LoginPage;

public class TC06_CreerNiveau extends BaseTest {

    @Test
    public void TC06_creerNiveau() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        LevelPage levelPage = new LevelPage(driver);

        // créer le test dans le rapport d'exécution
        test = extent.createTest("TC06 - Créer un niveau");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        
    }
}
