package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.StudentPage;

public class TC04_CreerEtudiant extends BaseTest {

    @Test
    public void TC04_creerEtudiant() {
        LoginPage loginPage       = new LoginPage(driver);
        DashboardPage dashboard   = new DashboardPage(driver);
        StudentPage studentPage   = new StudentPage(driver);

        test = extent.createTest("TC04 - Créer un étudiant");

        test.info("Se connecter à NeoSchool");
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        test.info("Cliquer sur le menu Students");
        dashboard.cliquerSurStudents();

        test.info("Cliquer sur New Students");
        studentPage.cliquerSurNewStudent();

        test.info("Saisir le prénom : Ahmed");
        studentPage.entrerPrenom("Ahmed");

        test.info("Saisir le nom : Askri");
        studentPage.entrerNom("Askri");

        test.info("Saisir la date de naissance : 22/08/2016");
        studentPage.entrerDateNaissance("22/08/2016");

        test.info("Sélectionner le genre : Male");
        studentPage.selectionnerGender("Male");

        test.info("Saisir le numéro d'admission : 601");
        studentPage.entrerAdmissionNumber("601");

        test.info("Uploader la photo");
        studentPage.uploaderPhoto("src/test/resources/testdata/image.png");
        test.info("Fermer le popup documentation si affiché");
        studentPage.fermerPopupSiAffiche();

        test.info("Cliquer sur Create");
        studentPage.cliquerSurCreate();

        test.info("Cliquer sur Create");
        studentPage.cliquerSurCreate();

        test.info("Vérifier le message Created");
        Assert.assertTrue(studentPage.isMessageCreatedAffiche(),
                "Le message 'Created' doit s'afficher");
    }
}