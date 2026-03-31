package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PhotoPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public PhotoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchImage(String keyword) {
        driver.get("https://wordpress.org/photos/?s=" + keyword);
    }


    public boolean isImageDisplayed() {
        wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("img"))
        );

        return driver.findElements(By.cssSelector("img")).size() > 0;
    }
}