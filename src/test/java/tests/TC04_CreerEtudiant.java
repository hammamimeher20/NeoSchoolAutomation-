package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC04_CreerEtudiant extends BaseTest {

    @Test
    public void TC04_creerEtudiant() {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        StudentPage studentPage = new StudentPage(driver);

        test = extent.createTest("TC04 - Créer un étudiant");

        // LOGIN
        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        // NAVIGATION
        dashboard.cliquerSurStudents();

        // ATTENTE PAGE
        studentPage.waitForStudentsPage();

        // CLICK NEW
        studentPage.clickNewStudent();

        // DATA UNIQUE
        String admission = "ADM" + System.currentTimeMillis();

        // FORM
        studentPage.fillFirstName("Meher");
        studentPage.fillLastName("Askri");

        // 🔥 FORMAT DATE CORRECT
        studentPage.fillDOB("2017-08-22");

        studentPage.selectGender("Male");
        studentPage.fillAdmission(admission);

        // CREATE
        studentPage.clickCreate();

        // DEBUG
        System.out.println("URL: " + driver.getCurrentUrl());

        // ASSERT PRO
        Assert.assertTrue(
                studentPage.isStudentCreated(),
                "Création échouée"
        );
    }
}