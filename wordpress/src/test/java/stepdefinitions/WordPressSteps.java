package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.HomePage;
import pages.PhotoPage;

public class WordPressSteps extends BaseTest {

    private HomePage home;
    private PhotoPage photo;

    @Given("I launch the WordPress site")
    public void launchSite() {
        setup();
        home = new HomePage(driver);
        home.openURL();
    }

    @Then("I verify the page title")
    public void verifyTitle() {
        Assert.assertTrue(home.getPageTitle().contains("WordPress"), "Title does not contain WordPress");
    }

    @When("I click on Get WordPress")
    public void clickGetWordPress() {
        home.hoverAndClickGetWordPress();
    }

    @Then("I verify Get WordPress text")
    public void verifyText() {
        Assert.assertTrue(driver.getPageSource().contains("Get WordPress"), "Get WordPress text not found");
    }

    @When("I navigate to Photo Directory")
    public void navigateToPhotoDirectory() {
        home.clickCommunity();
        photo = new PhotoPage(driver);
    }

    @And("I search for image {string}")
    public void searchImage(String name) {
        photo.searchImage(name);
    }

    @Then("images should be displayed")
    public void verifyImages() {
        Assert.assertTrue(photo.isImageDisplayed(), "Images are not displayed");
        tearDown();
    }
}