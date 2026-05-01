package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ClassPage;
import pages.DashboardPage;
import pages.LoginPage;

public class TC08_CreerClasseInfosValides extends BaseTest {

    @Test
    public void TC08_creerClasseInfosValides() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        ClassPage classPage = new ClassPage(driver);

        // créer le test dans le rapport d'exécution
        test = extent.createTest("TC08 - Créer une classe avec des informations valides");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        
    }
}
