package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC05_CreerEnseignant extends BaseTest {

    @Test
    public void TC05_creerEnseignant() {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        TeacherPage teacherPage = new TeacherPage(driver);

        loginPage.seConnecter("neoschool", "admin@neoschool.test", "edupassword!");

        dashboard.cliquerSurTeachers();
        teacherPage.clickNewTeacher();

        String email = "user" + System.currentTimeMillis() + "@test.com";

        teacherPage.fillFirstName("Mohamed");
        teacherPage.fillLastName("Ben Salah");

        // 🔥 FORMAT DATE CORRECT
        teacherPage.fillDOB("1985-05-12");

        teacherPage.fillEmail(email);
        teacherPage.selectGender("Male");
        teacherPage.fillPhone("59595959");
        teacherPage.fillPostalCode("2000");
        teacherPage.fillAddress("31 rue picaso");

        teacherPage.selectStatusActive();

        teacherPage.clickCreate();

        // DEBUG
        System.out.println("URL: " + driver.getCurrentUrl());

        // ASSERT PRO
        Assert.assertTrue(
                teacherPage.isTeacherCreated(),
                "Création enseignant échouée"
        );
    }
}