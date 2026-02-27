package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;
import org.testng.ITestContext;
import stepdefinitions.Hooks;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "timeline:target/cucumber-reports/timeline"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @BeforeClass(alwaysRun = true)
    public void setUpClass(ITestContext context) {

        // Get parameters from testng.xml
        String browser = context.getCurrentXmlTest().getParameter("browser");
        String cucumberTags = context.getCurrentXmlTest().getParameter("cucumber.filter.tags");
        String headlessParam = context.getCurrentXmlTest().getParameter("headless");

        if (browser != null && !browser.isEmpty()) {
            Hooks.browserName = browser;
        }

        if (cucumberTags != null && !cucumberTags.isEmpty()) {
            System.setProperty("cucumber.filter.tags", cucumberTags);
        }

        if (headlessParam != null && !headlessParam.isEmpty()) {
            Hooks.isHeadless = Boolean.parseBoolean(headlessParam);
        }

        super.setUpClass(context);
    }
}