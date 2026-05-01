package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.EditAdminPage;
import pages.LoginPage;
import pages.SchoolPage;

public class TC10_ModifierAdministrateurEcole extends BaseTest {

    @Test
    public void TC10_modifierAdministrateurEcole() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        SchoolPage schoolPage = new SchoolPage(driver);
        EditAdminPage editAdminPage = new EditAdminPage(driver);

        // créer le test dans le rapport d'exécution
        test = extent.createTest("TC10 - Modifier un administrateur d'école");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        
    }
}
