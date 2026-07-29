package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LandingPage;
import pages.LoginPage;
import pages.SearchPage;
import pages.ProductPage;
import pages.PaymentPage;

public class AmazonTest {

    WebDriver driver;

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");

    }

    @Test
    public void amazonPurchaseFlow() throws InterruptedException {

        // Landing Page
        LandingPage landing = new LandingPage(driver);
        landing.clickSignIn();

        // Login Page
        LoginPage login = new LoginPage(driver);
        login.enterEmail("8122846460");
        login.clickContinue();
        login.enterPassword("jan@1234");
        login.clickSignIn();

        // Search Page
        SearchPage search = new SearchPage(driver);
        search.searchProduct("watches");
        search.clickFirstProduct();

        // Product Page
        ProductPage product = new ProductPage(driver);
        product.switchToProductWindow();
        product.clickBuyNow();

        // Payment Page
        PaymentPage payment = new PaymentPage(driver);
       payment.selectUPI();
        payment.clickUsePaymentMethod();
        payment.clickupipayment();
        payment.dismissPopup();
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();

    }
}