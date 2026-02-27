package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import util.PropertiesReader;

public class TMKOCStepDefinitions {
    private PropertiesReader propertiesReader;
    private PropertiesReader pageObjectReader;

    public TMKOCStepDefinitions() {
        this.propertiesReader = new PropertiesReader("src/test/resources/config.properties");
        this.pageObjectReader = new PropertiesReader("src/test/resources/pageobject.properties");
    }

    @Given("Launch chrome Browser")
    public void launchChromeBrowser() {
        // Browser launch is handled by Hooks.setUp()
        Assert.assertNotNull(Hooks.getPage(), "Playwright page should be initialized by Hooks.");
    }

    @When("I provide {string} and open successflly")
    public void iProvideURLAndOpenSuccessfully(String urlKey) {
        String url = propertiesReader.getProperty(urlKey);
        if (url == null) {
            url = urlKey; // Fallback if key not found in properties, use the key as URL
        }
        Hooks.getPage().navigate(url);
        Assert.assertTrue(Hooks.getPage().url().contains("youtube.com"), "Failed to open YouTube successfully. Current URL: " + Hooks.getPage().url());
    }

    @When("I provide {string} in search box {string}")
    public void iProvideEpisodeInSearchBox(String episode, String searchBoxLocatorKey) {
        String locator = pageObjectReader.getProperty(searchBoxLocatorKey);
        Assert.assertNotNull(locator, "Locator for " + searchBoxLocatorKey + " not found in pageobject.properties");
        Hooks.getPage().locator(locator).fill(episode);
    }

    @When("I wait {string}")
    public void iWait(String waitType) {
        if (waitType.equals("Low")) {
            Hooks.getPage().waitForTimeout(2000);
        } else if (waitType.equals("Medium")) {
            Hooks.getPage().waitForTimeout(5000);
        } else if (waitType.equals("High")) {
            Hooks.getPage().waitForTimeout(10000);
        }
    }

    @Then("I click on {string}")
    public void iClickOn(String elementLocatorKey) {
        String locator = pageObjectReader.getProperty(elementLocatorKey);
        Assert.assertNotNull(locator, "Locator for " + elementLocatorKey + " not found in pageobject.properties");
        Hooks.getPage().locator(locator).click();
    }

    @Then("I scoll to view {string}")
    public void iScrollToView(String videoLocatorKey) {
        String locator = pageObjectReader.getProperty(videoLocatorKey);
        if (locator != null) {
             Hooks.getPage().locator(locator).scrollIntoViewIfNeeded();
        } else {
             // Fallback or just scroll if locator not found (though ideally should be found)
             Hooks.getPage().evaluate("window.scrollBy(0, 500)");
        }
        Hooks.getPage().waitForTimeout(1000);
    }

    @Then("I verify {string} available on present page")
    public void iVerifyVideoAvailableOnPresentPage(String videoTitleKey) {
        String locator = pageObjectReader.getProperty(videoTitleKey);
        Assert.assertNotNull(locator, "Locator for " + videoTitleKey + " not found in pageobject.properties");
        boolean isVideoPresent = Hooks.getPage().locator(locator).isVisible();
        Assert.assertTrue(isVideoPresent, videoTitleKey + " is not available on the present page.");
    }
}
