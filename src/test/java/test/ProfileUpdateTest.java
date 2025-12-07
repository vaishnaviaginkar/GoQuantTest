package test;


import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProfilePage;
import utilsnew.TestBase;
import utilsnew.TestData;

public class ProfileUpdateTest extends TestBase {

    @Test
    public void testUpdateProfile() {
        // login first
        utilsnew.Helpers.login(page, TestData.VALID_USER, TestData.VALID_PASS);
        Assert.assertTrue(utilsnew.Helpers.isLoggedIn(page));

        ProfilePage profile = new ProfilePage(page);
        profile.gotoProfile();
        String newFirst = "AutoFN" + System.currentTimeMillis()%1000;
        String newLast = "AutoLN";
        profile.updateProfile(newFirst, newLast);

        // Refresh / re-open and verify
        profile.gotoProfile();
        Assert.assertEquals(profile.getFirstName(), newFirst);
        Assert.assertEquals(profile.getLastName(), newLast);
    }
}
