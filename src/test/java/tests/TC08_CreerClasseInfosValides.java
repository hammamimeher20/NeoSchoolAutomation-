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
    public void TC08_creerClasseInfosValides() {
 
        LoginPage loginPage           = new LoginPage(driver);
        DashboardPage dashboardPage   = new DashboardPage(driver);
        AcademicYearPage academicPage = new AcademicYearPage(driver);
        ClassPage classPage           = new ClassPage(driver);
 
        test = extent.createTest("TC08 - Créer une classe avec des informations valides");
 
        // LOGIN
        test.info("Connexion à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");
 
        // ACADEMIC YEAR
        test.info("Ouvrir Academic Years");
        dashboardPage.cliquerSurAcademicYears();
 
        test.info("Définir 2026/2027 comme année courante");
        academicPage.setAcademicYearAsCurrent("2026/2027");
 
        // CLASSES
        test.info("Ouvrir Classes");
        dashboardPage.cliquerSurClasses();
 
        test.info("Cliquer sur New Class");
        classPage.cliquerSurNewClass();
 
        // NOM en premier (Livewire peut resetter le champ après select du niveau)
        String className = "Classe_" + System.currentTimeMillis();
 
        test.info("Saisir le nom : " + className);
        classPage.entrerNom(className);
 
        test.info("Sélectionner Niveau 1");
        classPage.selectionnerNiveau("Niveau 1");
 
        // FIX : suppression du WebDriverWait attributeToBe(level_id, "value", "")
        // → level_id vient d'être sélectionné (value="32"), il ne repassera jamais à ""
        // → TimeoutException systématique — cette ligne est supprimée
 
        // CREATE
        test.info("Cliquer sur Create");
        classPage.cliquerSurCreate();
 
        // VALIDATION
        test.info("Vérifier le message Created");
        Assert.assertTrue(
            classPage.isMessageCreatedAffiche(),
            "Le message de succès 'Created' doit s'afficher"
        );
 
        test.pass("TC08 PASS - Classe créée avec succès : " + className);
    }
}