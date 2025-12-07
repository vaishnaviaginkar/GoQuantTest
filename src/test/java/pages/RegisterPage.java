package pages;



import com.microsoft.playwright.Page;

public class RegisterPage {
    private final Page page;
    private final String url = "https://buggy.justtestit.org/register";
    private final String firstName = "input#firstName";
    private final String lastName = "input#lastName";
    private final String userInput = "input#username";
    private final String password = "input#password";
    private final String confirmPassword = "input#confirmPassword";
    private final String submitBtn = "button[type='submit']";

    public RegisterPage(Page page) { this.page = page; }

    public void gotoRegisterPage() {
        page.navigate(url);
        page.waitForLoadState();
    }

    public void register(String fName, String lName, String username, String pwd, String confirmPwd) {
        page.fill(firstName, fName);
        page.fill(lastName, lName);
        page.fill(userInput, username);
        page.fill(password, pwd);
        page.fill(confirmPassword, confirmPwd);
        page.click(submitBtn);
        page.waitForLoadState();
    }

    public String getMessage() {
        // Update selector depending on site behavior
        return page.locator(".alert-success, .alert-info, .alert").first().innerText();
    }
}
