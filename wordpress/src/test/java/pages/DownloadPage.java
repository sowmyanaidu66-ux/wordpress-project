package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class DownloadPage {

    private WebDriver driver;

    public DownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get the main heading text
    public String getText() {
        return driver.findElement(By.tagName("h1")).getText();
    }
}