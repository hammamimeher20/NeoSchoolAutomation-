 package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AcademicYearPage;
import pages.DashboardPage;
import pages.LoginPage;

public class TC02_CreerAnneeAcademique extends BaseTest {

    @Test
    public void TC02_creerAnneeAcademique() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        AcademicYearPage academicYearPage = new AcademicYearPage(driver);

        test = extent.createTest("TC02 - Créer une année académique");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Cliquer sur le menu Academic Years");
        dashboardPage.cliquerSurAcademicYears();

        test.info("Cliquer sur le bouton New Academic Years");
        academicYearPage.cliquerSurNewAcademicYear();

        test.info("Vérifier que Start Date contient 15/09/2026 par défaut");
        Assert.assertEquals(academicYearPage.getStartDate(), "2026-09-15",
                "Start Date doit contenir 15/09/2026 par défaut");

        test.info("Vérifier que End Date contient 30/06/2027 par défaut");
        Assert.assertEquals(academicYearPage.getEndDate(), "2027-06-30",
                "End Date doit contenir 30/06/2027 par défaut");

        test.info("Saisir l'année académique : 2026/2027");
        academicYearPage.entrerAnneeAcademique("2026/2027");

        test.info("Saisir les détails");
        academicYearPage.entrerDetails(
            "Année académique couvrant les deux semestres avec les périodes d'examens et les activités pédagogiques."
        );

        test.info("Désactiver le toggle Import data");
        academicYearPage.desactiverImportData();

        test.info("Cliquer sur le bouton Create");
        academicYearPage.cliquerSurCreate();

        test.info("Vérifier que le message de succès s'affiche");
        Assert.assertTrue(academicYearPage.isMessageSuccesAffiche(),
                "Le message 'Academic Year has been created successfully !' doit s'afficher");
    }
}