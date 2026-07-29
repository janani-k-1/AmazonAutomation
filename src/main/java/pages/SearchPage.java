package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Search Text Box
    @FindBy(xpath = "//*[@id='twotabsearchtextbox']")
    WebElement searchBox;

    // Search Button
    @FindBy(xpath = "//*[@id='nav-search-submit-button']")
    WebElement searchButton;

    @FindBy(xpath = "(//div[@data-cy='image-container']//a)[1]")
    WebElement firstProduct;

    // Enter Product Name
    public void enterProduct(String product) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.sendKeys(product);
    }

    // Click Search Button
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        searchButton.click();
    }

    // Search Product using Enter Key
    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
    }

    // Click First Product
    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        firstProduct.click();
    }
}