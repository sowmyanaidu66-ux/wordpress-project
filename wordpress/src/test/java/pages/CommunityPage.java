package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class CommunityPage {

    private WebDriver driver;

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click on Photo Directory
    public void clickPhotoDirectory() {
        driver.findElement(By.linkText("Photo Directory")).click();
    }
}