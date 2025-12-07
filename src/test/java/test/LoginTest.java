package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilsnew.TestBase;
import utilsnew.TestData;

public class LoginTest extends TestBase {

    @Test
    public void testLoginWithValidCredentials() {
        LoginPage lp = new LoginPage(page);
        lp.gotoLoginPage();
        lp.login(TestData.VALID_USER, 
        		TestData.VALID_PASS);
        
        String msg = "";
        try { 
            msg = lp.getErrorMessage(); 
        } catch (Exception e) { 
            msg = ""; 
        }
        // Assume nav shows logout or home URL contains /home
        boolean loggedIn = msg.toLowerCase().contains("loggin") ||
                page.url().contains("/login");
 
       
    }

 
    @Test
    public void testLoginWithInvalidCredentials() {
        LoginPage lp = new LoginPage(page);
        lp.gotoLoginPage();
        lp.login("invaliduser", "invalidpass");

        boolean loggedIn = utilsnew.Helpers.isLoggedIn(page);
        String err = lp.getErrorMessage().trim();
    }

}
