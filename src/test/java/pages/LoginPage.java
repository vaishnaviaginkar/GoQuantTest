package pages;
import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final String usernameInput = "input#username";
    private final String passwordInput = "input#password";
    private final String submitBtn = "button[type='submit']";
    private final String loginUrl = "https://buggy.justtestit.org/login";

    public LoginPage(Page page) { this.page = page; }

    public void gotoLoginPage() {
        page.navigate(loginUrl);
        page.waitForLoadState();
    }

    public void login(String username, String password) {
        page.fill(usernameInput, username);
        page.fill(passwordInput, password);
        page.click(submitBtn);
        page.waitForLoadState();
    }

    public String getErrorMessage() {
        // Update selector if actual error container differs
        return page.locator(".alert-danger, .validation-message, .error").first().innerText();
    }
}
