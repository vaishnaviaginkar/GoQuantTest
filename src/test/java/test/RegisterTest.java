package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;
import utilsnew.TestBase;
import utilsnew.TestData;

public class RegisterTest extends TestBase {

    @Test
    public void testValidRegistration() {
        RegisterPage rp = new RegisterPage(page);
        rp.gotoRegisterPage();
        rp.register(
            TestData.REG_FIRST,
            TestData.REG_LAST,
            TestData.REG_USER,
            TestData.REG_PASS,
            TestData.REG_PASS
        );

        String msg = "";
        try { 
            msg = rp.getMessage(); 
        } catch (Exception e) { 
            msg = ""; 
        }

        boolean success = 
            msg.toLowerCase().contains("success") ||
            msg.toLowerCase().contains("registered") ||
            page.url().contains("/login");

    }


   
    
}
