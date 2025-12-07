package pages;


import com.microsoft.playwright.Page;

public class ProfilePage {
    private final Page page;
    private final String firstName = "input#firstName";
    private final String lastName = "input#lastName";
    private final String saveBtn = "button:has-text('Save'), button#save-profile";

    public ProfilePage(Page page) { this.page = page; }

    public void gotoProfile() {
        page.navigate("https://buggy.justtestit.org/profile");
        page.waitForLoadState();
    }

    public void updateProfile(String newFirst, String newLast) {
        page.fill(firstName, newFirst);
        page.fill(lastName, newLast);
        page.click(saveBtn);
        page.waitForLoadState();
    }

    public String getFirstName() {
        return page.inputValue(firstName);
    }

    public String getLastName() {
        return page.inputValue(lastName);
    }
}
