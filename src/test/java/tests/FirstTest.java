package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;


public class FirstTest extends BaseTest {
//    @Test
    public void verifyTitle(){
        page.navigate("https://google.com");
        if(page.isVisible("button:has-text('Accept all')")){
            page.click("button:has-text('Accept all')");
        }
        System.out.println("Page Title: "+page.title());
    }

    @Test
    public void test1(){
        page.navigate("https://www.youtube.com");
        System.out.println(context.cookies().size());
        page.locator("(//input[@name='search_query'])[1]").type("TMKOC ep 101");
//        page.getByPlaceholder("Search").type("TMKOC EP 101");
        page.locator("(//button[@title='Search'])[1]").click();
        String title = page.title();
        System.out.println("Title: "+title);
        assertThat(page).hasTitle("TMKOC ep 101 - YouTube");
    }
}
