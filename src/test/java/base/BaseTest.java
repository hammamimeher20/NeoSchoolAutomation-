package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BaseTest {
    // (1 seule classe pour : driver + Extent + screenshot + teardown)

    protected WebDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;

    // l'adresse de l'application NeoSchool
    protected final String baseUrl = "https://app.neoschool.innoteam.tn/neoschool";

    // le chemin du rapport d'exécution final du test
    private static final String reportDir =
            System.getProperty("user.dir") + File.separator + "test-output" + File.separator + "custom-report";

    // @BeforeSuite s'exécute une seule fois avant tous les tests
    @BeforeSuite
    public void beforeSuite() {
        // créer le dossier du rapport s'il n'existe pas
        new File(reportDir).mkdirs();

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter(
                reportDir + File.separator + "Execution Results - " + timestamp + ".html"
        );
        htmlReporter.config().setDocumentTitle("NeoSchool Automation Report");
        htmlReporter.config().setReportName("Tests Fonctionnels NeoSchool");
        htmlReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    // @BeforeMethod s'exécute avant chaque test
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-debugging-port=0");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    // @AfterMethod s'exécute après chaque test
    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if (test != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail("ÉCHOUÉ : " + result.getName());
                test.fail(result.getThrowable());
                // capture d'écran en cas d'échec
                String path = prendreScreenshot(result.getName());
                test.addScreenCaptureFromPath(path);
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("IGNORÉ : " + result.getName());
            } else {
                test.pass("RÉUSSI : " + result.getName());
            }
        }
        if (driver != null) driver.quit();
    }

    // @AfterSuite s'exécute une seule fois à la fin de tous les tests
    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush();
    }

    // méthode pour prendre une capture d'écran
    private String prendreScreenshot(String nomScreenshot) throws IOException {
        String dateName = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String destination = reportDir + File.separator + nomScreenshot + "_" + dateName + ".png";
        FileUtils.copyFile(source, new File(destination));
        return destination;
    }
}
