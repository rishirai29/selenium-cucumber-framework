package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/** Starts a browser before each scenario and closes it afterwards. */
public class Hooks {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    // Run with -DkeepOpen=true to leave the browser open for you to close yourself
    private static boolean keepOpen() {
        return Boolean.parseBoolean(System.getProperty("keepOpen", "false"));
    }

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        String[] headlessArgs = {"--headless=new", "--no-sandbox",
                "--disable-dev-shm-usage", "--window-size=1920,1080"};

        if (browser.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments(headlessArgs);
            }
            if (keepOpen()) {
                options.setExperimentalOption("detach", true);
            }
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments(headlessArgs);
            }
            if (keepOpen()) {
                options.setExperimentalOption("detach", true);
            }
            driver = new ChromeDriver(options);
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure screenshot");
            }
            if (!keepOpen()) {
                driver.quit();
            }
        }
    }
}