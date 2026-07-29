package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Buy Now Button
    @FindBy(xpath = "//*[@id='buy-now-button']")
    WebElement buyNowButton;

    // Switch to Product Window
    public void switchToProductWindow() {

        String parentWindow = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // Wait until Buy Now button is visible in the new window
        wait.until(ExpectedConditions.visibilityOf(buyNowButton));
    }

    // Click Buy Now
    public void clickBuyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(buyNowButton));
        buyNowButton.click();
    }
}