package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    
    private By menuItem(String label) {
        return By.xpath("//span[contains(@class,'fi-sidebar-item-label') and normalize-space()='" + label + "']");
    }

    private final By dashboardTitle =
            By.xpath("//h1[contains(@class,'fi-header-heading')]");

    // Vérification Dashboard
    public boolean isOnDashboard() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle));
            System.out.println("✅ Dashboard affiché");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Dashboard non affiché");
            return false;
        }
    }
    
    private final By menuCourses =
            By.xpath("//a[contains(@href,'courses') " +
                     "and not(contains(@href,'create'))]");

    public void cliquerSurCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(
                menuCourses)).click();
        System.out.println(" Menu cliqué: Courses");
    }

    
    public void clickMenu(String menu) {

        // attendre que tout modal soit fermé
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//div[contains(@class,'fi-modal') or contains(@x-ref,'modalContainer')]")
        ));

        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(menuItem(menu))
        );

        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", element);

        System.out.println(" Menu cliqué: " + menu);
    }

    
    public void cliquerSurTeachers() {
        clickMenu("Teachers");
    }

    public void cliquerSurStudents() {
        clickMenu("Students");
    }

    public void cliquerSurAcademicYears() {
        clickMenu("Academic Years");
    }

    public void cliquerSurTerms() {
        clickMenu("Terms");
    }

    public void cliquerSurLevels() {
        clickMenu("Levels");
    }

    public void cliquerSurClasses() {
        clickMenu("Classes");
    }

    public void cliquerSurSchools() {
        clickMenu("Schools");
    }
}