package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class ModelDetailsPage {
    private final Page page;
    private final String voteButton = "button:has-text('Vote'), button#vote"; // adjust
    private final String commentInput = "textarea#comment, textarea[name='comment']";
    private final String submitComment = "button:has-text('Submit'), button#submit-comment";
    private final String commentList = ".comment-list .comment, .comments .comment";

    public ModelDetailsPage(Page page) { this.page = page; }

    public void gotoModel(String modelUrlPath) {
        page.navigate("https://buggy.justtestit.org" + modelUrlPath);
        page.waitForLoadState();
    }

    public void addVote() {
        page.click(voteButton);
        page.waitForLoadState();
    }

    public void addComment(String comment) {
        page.fill(commentInput, comment);
        page.click(submitComment);
        page.waitForSelector(commentList, new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public int getCommentsCount() {
        Locator comments = page.locator(commentList);
        return comments.count();
    }
}
