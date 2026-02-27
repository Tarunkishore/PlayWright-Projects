package stepdefinitions;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    public static ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    public static ThreadLocal<Browser> browser = new ThreadLocal<>();
    public static ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    public static ThreadLocal<Page> page = new ThreadLocal<>();

    public static String browserName = "chrome";
    public static boolean isHeadless = false;

    @Before
    public void setUp() {
        playwright.set(Playwright.create());

        BrowserType.LaunchOptions launchOptions =
                new BrowserType.LaunchOptions().setHeadless(isHeadless);

        switch (browserName.toLowerCase()) {
            case "firefox":
                browser.set(playwright.get().firefox().launch(launchOptions));
                break;
            case "webkit":
                browser.set(playwright.get().webkit().launch(launchOptions));
                break;
            case "chrome":
            default:
                browser.set(playwright.get().chromium().launch(launchOptions));
                break;
        }

        context.set(browser.get().newContext());
        page.set(context.get().newPage());
    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) {
        if (page.get() != null) {

            byte[] screenshot = page.get()
                    .screenshot(new Page.ScreenshotOptions().setFullPage(true));

            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }

    @After
    public void tearDown() {

        if (page.get() != null) {
            page.get().close();
            page.remove();
        }

        if (context.get() != null) {
            context.get().close();
            context.remove();
        }

        if (browser.get() != null) {
            browser.get().close();
            browser.remove();
        }

        if (playwright.get() != null) {
            playwright.get().close();
            playwright.remove();
        }
    }

    public static Page getPage() {
        return page.get();
    }
}