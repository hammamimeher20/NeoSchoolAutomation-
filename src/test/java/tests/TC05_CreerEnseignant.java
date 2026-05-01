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

       
       // String email = "user" + System.currentTimeMillis() + "@test.com";

      
        teacherPage.fillFirstName("Mohamed");
        teacherPage.fillLastName("Ben Salah");
        teacherPage.fillDOB("12/05/1985");
        teacherPage.fillEmail("mohamed.bensalah@futureacademy.com");
        teacherPage.selectGender("Male");
        teacherPage.fillPhone("59595959");
        teacherPage.fillPostalCode("2000");
        teacherPage.fillAddress("31 rue picaso");

      
        teacherPage.selectStatusActive();

     
        teacherPage.uploadPhoto("C:\\images\\photo.jpg");

       
        teacherPage.waitAndClosePopup();

    
        teacherPage.clickCreate();

       
        Assert.assertTrue(
                teacherPage.isSuccessMessageDisplayed(),
                "Création échouée"
        );
    }
}