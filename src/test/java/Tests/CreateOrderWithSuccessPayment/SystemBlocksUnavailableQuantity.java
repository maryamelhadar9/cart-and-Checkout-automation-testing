package Tests.CreateOrderWithSuccessPayment;

import Pages.CheckoutPage;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class SystemBlocksUnavailableQuantity extends BaseTest {


    @Test
    public void verifySystemBlocksCheckoutWhenQuantityExceedsStock() throws InterruptedException {

        HomePage homePage = new HomePage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);

        homePage.searchForProduct("HTC Touch HD");
        homePage.addProductToCart();
        checkoutPage.goToShoppingCart();


        // update
        checkoutPage.updateProductQuantity("1000");

        // First Assertion
        String actualWarningText = checkoutPage.getStockWarningText();
        String expectedWarningText = "Products marked with *** are not available in the desired quantity or not in stock!";

        Assert.assertTrue(actualWarningText.contains(expectedWarningText),
                "Verification Failed: Stock warning message did not appear or text is incorrect!");

        //  Checkout button
        checkoutPage.clickOnCheckout();

        // Second Assertionة
        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("route=checkout/checkout"),
                "🚨 BUG FOUND: System allowed proceeding to Checkout screen even though product quantity exceeds stock!");

        Thread.sleep(2000);
    }


}
