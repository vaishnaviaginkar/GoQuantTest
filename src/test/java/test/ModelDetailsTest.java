package test;



import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ModelDetailsPage;
import utilsnew.TestBase;

public class ModelDetailsTest extends TestBase {

    @Test
    public void testModelDetailsLoads() {
        ModelDetailsPage md = new ModelDetailsPage(page);
        // Example path; update to a real model path from site (e.g. "/model/123")
        String exampleModelPath = "/model/1"; // change as per actual site
        md.gotoModel(exampleModelPath);
        int comments = md.getCommentsCount();
        Assert.assertTrue(comments >= 0, "Model details loaded but comments count check failed.");
    }
}
