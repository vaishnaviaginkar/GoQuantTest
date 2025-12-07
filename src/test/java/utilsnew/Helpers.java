package utilsnew;



import com.microsoft.playwright.Page;

public class Helpers {
    public static void login(Page page, String username, String password) {
        page.navigate(TestData.BASE_URL + "/login");
        page.fill("input#username", username);
        page.fill("input#password", password);
        page.click("button[type='submit']");
    }

    public static boolean isLoggedIn(Page page) {
        // Adjust selector: check for logout link or profile presence
        return page.locator("a[href='/logout'], a#logout").count() > 0 || page.url().contains("/home");
    }
}

