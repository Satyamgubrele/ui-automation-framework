package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class SeleniumTest {

    private WebDriver driver;

    @BeforeClass
    public void setupClass() {
        // Optional: set ChromeDriver path if not in system PATH
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
    }

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");               // Run in headless mode for CI
        options.addArguments("--no-sandbox");             // Required in some CI environments
        options.addArguments("--disable-dev-shm-usage");  // Prevent memory issues
        options.addArguments("--window-size=1920,1080");  // Ensure consistent viewport

        driver = new ChromeDriver(options);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void openGoogle() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google'");
    }
}
