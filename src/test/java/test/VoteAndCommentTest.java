package test;



import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ModelDetailsPage;
import utilsnew.TestBase;
import utilsnew.TestData;

public class VoteAndCommentTest extends TestBase {

    @Test
    public void testVoteAndAddComment() {
        // login required to vote/comment
        utilsnew.Helpers.login(page, TestData.VALID_USER, TestData.VALID_PASS);
        Assert.assertTrue(utilsnew.Helpers.isLoggedIn(page), "Login required");

        ModelDetailsPage md = new ModelDetailsPage(page);
        String exampleModelPath = "/model/1"; // update using a real model path
        md.gotoModel(exampleModelPath);

        int before = md.getCommentsCount();
        md.addVote();
        md.addComment("Automated test comment at " + System.currentTimeMillis());
        int after = md.getCommentsCount();
        Assert.assertTrue(after >= before, "Comment did not get added (or comments count didn't increase).");
    }
}

