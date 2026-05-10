package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ClassPage;
import pages.DashboardPage;
import pages.LoginPage;

public class TC07_CreerClasseInfosIncompletes extends BaseTest {

    @Test
    public void TC07_creerClasseInfosIncompletes() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        ClassPage classPage = new ClassPage(driver);

        // créer le test dans le rapport d'exécution
        test = extent.createTest("TC07 - Créer une classe avec des informations incomplètes");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Cliquer sur le menu Classes");
        dashboardPage.cliquerSurClasses();

        test.info("Cliquer sur le bouton New Classes");
        classPage.cliquerSurNewClass();

        test.info("Laisser Levels vide, renseigner Name : Classes A");
        classPage.entrerNom("Classes A");

        test.info("Cliquer sur Create sans sélectionner un niveau");
        classPage.cliquerSurCreate();

        test.info("Vérifier qu'un message d'erreur s'affiche");
        Assert.assertTrue(classPage.isMessageErreurAffiche(),
                "Un message d'erreur doit s'afficher quand le champ Levels est vide");

        test.info("Sélectionner le niveau Niveau 1, laisser Name vide");
        classPage.selectionnerNiveau("Niveau 1");

        test.info("Cliquer sur Create sans saisir le nom");
        classPage.cliquerSurCreate();

        test.info("Vérifier qu'un message d'erreur s'affiche");
        Assert.assertTrue(classPage.isMessageErreurAffiche(),
                "Un message d'erreur doit s'afficher quand le champ Name est vide");
    }
}
