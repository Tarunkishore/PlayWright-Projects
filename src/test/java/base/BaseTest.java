package base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.Collections;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setup(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setHeadless(false).setSlowMo(2000)
                        .setArgs(Collections.singletonList("--start-maximized")));
//        context = browser.newContext();
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        page = context.newPage();
        
    }

    @AfterMethod
    public void teardown(){
        if(context != null){
            context.close();
        }
        if(browser!=null) {
            browser.close();
        }
        if(playwright!=null){
            playwright.close();
        }
    }
}
