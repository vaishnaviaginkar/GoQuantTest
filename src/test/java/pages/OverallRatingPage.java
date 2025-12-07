package pages;



import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OverallRatingPage {
    private final Page page;
    private final String modelListSelector = ".container .card, .car-list .card, .col-md-4"; // adjust to real structure
    private final String sortByRank = "text=Rank, button#rank, select#sort"; // adjust
    private final String sortByVotes = "text=Votes, button#votes";
    private final String nextPage = "a[rel='next'], button#next";

    public OverallRatingPage(Page page) { this.page = page; }

    public void gotoOverall() {
        page.navigate("https://buggy.justtestit.org/");
        // click overall rating link if needed
        page.click("a:has-text('Overall Rating')");
        page.waitForLoadState();
    }

    public int countModels() {
        Locator models = page.locator(modelListSelector);
        return models.count();
    }

    public void sortBy(String type) {
        if ("rank".equalsIgnoreCase(type)) {
            // try candidate selectors
            if (page.locator("text=Rank").count() > 0) page.click("text=Rank");
            else if (page.locator("button#sort-rank").count() > 0) page.click("button#sort-rank");
        } else if ("votes".equalsIgnoreCase(type)) {
            if (page.locator("text=Votes").count() > 0) page.click("text=Votes");
            else if (page.locator("button#sort-votes").count() > 0) page.click("button#sort-votes");
        }
        page.waitForLoadState();
    }

    public void goToNextPageIfExists() {
        if (page.locator(nextPage).count() > 0 && page.locator(nextPage).isEnabled()) {
            page.click(nextPage);
            page.waitForLoadState();
        }
    }
}
