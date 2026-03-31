package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class WordPressTests extends BaseTest {

    @Test
    public void verifyHomePageTitle() {
        setup();
        HomePage homePage = new HomePage(driver);
        homePage.openURL();

        // Correct method name
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.contains("WordPress"));

        tearDown();
    }
}