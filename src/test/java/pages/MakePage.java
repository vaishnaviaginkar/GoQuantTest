package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MakePage {
    private final Page page;
    // Example: link text uses make name
    private final String makeLinks = "a.make"; // adjust to site
    private final String modelCards = ".model-list .card";

    public MakePage(Page page) { this.page = page; }

    public void openMake(String makeName) {
        // Click the make link by text
        page.click("a:has-text('" + makeName + "')");
        page.waitForLoadState();
    }

    public int countModelsForMake() {
        Locator cards = page.locator(modelCards);
        return cards.count();
    }
}
