package test;



import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.NavBar;
import utilsnew.TestBase;

public class NavigationLinksTest extends TestBase {

    @Test
    public void testHeaderFooterNavigation() {
        HomePage home = new HomePage(page);
        home.goToHome();

        // NavBar home link
        NavBar nav = new NavBar(page);
        nav.navigateToHome();

        // Try overall rating link
        home.navigateToOverallRating();
        Assert.assertTrue(page.url().contains("overall") || page.locator("text=Overall Rating").count() > 0);

        // Optionally test footer links or other nav items similarly
    }
}

