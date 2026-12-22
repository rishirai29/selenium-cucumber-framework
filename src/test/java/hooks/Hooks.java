package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.util.HashMap;
import java.util.Map;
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

    // Stops the browser's password-leak pop-up, which can swallow clicks after login
    private static Map<String, Object> noPasswordPopups() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        return prefs;
    }

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        String[] headlessArgs = {"--headless=new", "--no-sandbox",
                "--disable-dev-shm-usage", "--window-size=1920,1080"};

        if (browser.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.setExperimentalOption("prefs", noPasswordPopups());
            options.addArguments("--disable-features=PasswordLeakDetection");
            if (headless) {
                options.addArguments(headlessArgs);
            }
            if (keepOpen()) {
                options.setExperimentalOption("detach", true);
            }
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", noPasswordPopups());
            options.addArguments("--disable-features=PasswordLeakDetection");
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