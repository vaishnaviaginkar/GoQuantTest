package pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private final Page page;
    private final String overallRatingLink = "a:has-text('Overall Rating'), a[href='/overall']";
    private final String profileLink = "a:has-text('Profile'), a[href='/profile']";

    public HomePage(Page page) { this.page = page; }

    public void goToHome() {
        page.navigate("https://buggy.justtestit.org/");
        page.waitForLoadState();
    }

    public void navigateToOverallRating() {
        page.click(overallRatingLink);
        page.waitForLoadState();
    }

    public void navigateToProfile() {
        page.click(profileLink);
        page.waitForLoadState();
    }
}
