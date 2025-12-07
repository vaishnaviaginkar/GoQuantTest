package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.NavBar;
import utilsnew.TestBase;
import utilsnew.TestData;

public class LogoutTest extends TestBase {

    @Test
    public void testLogout() {
        // Login first
        utilsnew.Helpers.login(page, TestData.VALID_USER, TestData.VALID_PASS);
        Assert.assertTrue(utilsnew.Helpers.isLoggedIn(page), "Precondition failed: couldn't log in.");

        NavBar nav = new pages.NavBar(page);
        nav.logout();

        // After logout, ensure login link/button visible or URL not contains /home
        boolean loggedIn = utilsnew.Helpers.isLoggedIn(page);
        Assert.assertFalse(loggedIn, "User should be logged out.");
    }
}

