package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class TC01_SeConnecterANeoschool extends BaseTest {

    @Test
    public void TC01_seConnecterANeoschool() {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        test = extent.createTest("TC01 - Se connecter à NeoSchool");

        
        test.info("Vérifier que la page Login est affichée");
        Assert.assertTrue(
                driver.getCurrentUrl().contains("login"),
                "La page login doit être affichée"
        );

        
        test.info("Se connecter avec des identifiants valides");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        
        test.info("Vérifier que le Dashboard s'affiche");
        Assert.assertTrue(
                dashboardPage.isOnDashboard(),
                "Le Dashboard doit être affiché"
        );
    }
}