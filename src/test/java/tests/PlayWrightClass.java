package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;

 class PlaywrightTest {
    Playwright playwright;
    Browser browser;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }

    @AfterClass
    public void teardown() {
        browser.close();
        playwright.close();
    }

    @Test
    public void openGoogle() {
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.google.com");
        Assert.assertTrue(page.title().contains("Google"));
        context.close();
    }
}
