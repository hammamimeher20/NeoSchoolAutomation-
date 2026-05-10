package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AcademicYearPage;
import pages.ClassPage;
import pages.DashboardPage;
import pages.LoginPage;

public class TC08_CreerClasseInfosValides extends BaseTest {

    @Test
    public void TC08_creerClasseInfosValides() throws InterruptedException {

        LoginPage loginPage           = new LoginPage(driver);
        DashboardPage dashboardPage   = new DashboardPage(driver);
        AcademicYearPage academicPage = new AcademicYearPage(driver);
        ClassPage classPage           = new ClassPage(driver);

        test = extent.createTest("TC08 - Créer une classe avec des informations valides");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Définir 2026/2027 comme année courante");
        dashboardPage.cliquerSurAcademicYears();
        academicPage.setAcademicYearAsCurrent("2026/2027");

        test.info("Aller sur Classes");
        dashboardPage.cliquerSurClasses();

        test.info("Cliquer New Classes");
        classPage.cliquerSurNewClass();

        // NOM EN PREMIER — avant le niveau pour éviter que Livewire efface le champ
        String className = "Classe_" + System.currentTimeMillis();
        test.info("Saisir le nom : " + className);
        classPage.entrerNom(className);

        // NIVEAU EN SECOND
        test.info("Sélectionner le niveau : Niveau 1");
        classPage.selectionnerNiveau("Niveau 1");

        // attendre stabilisation Livewire
        Thread.sleep(1500);

        test.info("Cliquer Create");
        classPage.cliquerSurCreate();

        test.info("Vérifier le message Created");
        Assert.assertTrue(
            classPage.isMessageCreatedAffiche(),
            "Le message 'Created' doit s'afficher"
        );

        test.pass("TC08 PASS - Classe créée : " + className);
    }
    
}