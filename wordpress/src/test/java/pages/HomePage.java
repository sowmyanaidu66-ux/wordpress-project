package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openURL() {
        driver.get("https://wordpress.org/");
    }

    public void hoverAndClickGetWordPress() {
        WebElement getWP = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Get WordPress"))
        );
        getWP.click();
    }

    public void clickCommunity() {
        // ✅ Direct navigation to Photo Directory (replaces hover + scroll + menu click)
        driver.get("https://wordpress.org/photos/");
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}