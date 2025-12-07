package pages;


import com.microsoft.playwright.Page;

public class NavBar {
    private final Page page;
    private final String logout = "a:has-text('Logout'), a[href='/logout'], a#logout";
    private final String home = "a:has-text('Home'), a[href='/']";

    public NavBar(Page page) { this.page = page; }

    public void logout() {
        if (page.locator(logout).count() > 0) {
            page.click(logout);
            page.waitForLoadState();
        }
    }

    public void navigateToHome() {
        page.click(home);
        page.waitForLoadState();
    }
}
