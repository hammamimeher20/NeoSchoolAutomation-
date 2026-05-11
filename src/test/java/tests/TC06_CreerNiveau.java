package tests;
 
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AcademicYearPage;
import pages.DashboardPage;
import pages.LevelPage;
import pages.LoginPage;
 
public class TC06_CreerNiveau extends BaseTest {
 
    @Test
    public void TC06_creerNiveau() {
 
        LoginPage loginPage           = new LoginPage(driver);
        DashboardPage dashboardPage   = new DashboardPage(driver);
        AcademicYearPage academicPage = new AcademicYearPage(driver);
        LevelPage levelPage           = new LevelPage(driver);
 
        test = extent.createTest("TC06 - Créer un niveau");
 
        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");
 
        // FIX 2 : "2027/2028" remplacée par "2026/2027"
        // L'année 2027/2028 n'existe probablement pas en base → TC06 échouait systématiquement
        test.info("Définir 2026/2027 comme année courante");
        dashboardPage.cliquerSurAcademicYears();
        academicPage.setAcademicYearAsCurrent("2026/2027");
 
        test.info("Aller sur Levels");
        dashboardPage.cliquerSurLevels();
 
        test.info("Cliquer New Levels");
        levelPage.cliquerSurNewLevel();
 
        // Étape 1 — champ vide
        test.info("Laisser le champ Name vide et cliquer Create");
        levelPage.cliquerSurCreate();
 
        test.info("Vérifier message d'erreur");
        Assert.assertTrue(
            levelPage.isMessageErreurAffiche(),
            "Un message d'erreur doit s'afficher si le nom est vide"
        );
 
        // Étape 2 — nom valide
        test.info("Saisir le nom : Niveau 1");
        levelPage.entrerNom("Niveau 1");
 
        test.info("Cliquer Create");
        levelPage.cliquerSurCreate();
 
        test.info("Vérifier le message Created");
        Assert.assertTrue(
            levelPage.isMessageCreatedAffiche(),
            "Le message 'Created' doit s'afficher"
        );
 
        test.pass("TC06 PASS - Niveau 1 créé avec succès");
    }
}