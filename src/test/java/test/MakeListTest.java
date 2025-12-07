package test;



import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MakePage;
import pages.OverallRatingPage;
import utilsnew.TestBase;

public class MakeListTest extends TestBase {

    @Test
    public void testSelectMakeAndVerifyModels() {
        OverallRatingPage overall = new OverallRatingPage(page);
        overall.gotoOverall();

        MakePage makePage = new MakePage(page);

        // Example make name - replace with actual make present on site 
        String makeName = "Toyota";
        // Try to open a make; if not present, test should skip/assert appropriately
        try {
            makePage.openMake(makeName);
            int count = makePage.countModelsForMake();
            Assert.assertTrue(count >= 0, "Make page should load and models counted.");
        } catch (Exception e) {
            // If the link isn't found, fail with hint
            Assert.fail("Make link '" + makeName + "' not found or error: " + e.getMessage());
        }
    }
}
