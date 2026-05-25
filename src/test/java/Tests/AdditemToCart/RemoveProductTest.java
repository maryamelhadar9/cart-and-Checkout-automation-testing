package Tests.AdditemToCart;

import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class RemoveProductTest extends BaseTest {

    @Test
    public void verifyUserCanRemoveProductFromShoppingCart() throws InterruptedException {

        HomePage homePage = new HomePage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);


        homePage.searchForProduct("HTC Touch HD");
        homePage.addProductToCart();
        checkoutPage.goToShoppingCart();

        cartPage.removeProductFromCart();

        driver.navigate().refresh();

        String actualMessage = cartPage.getEmptyCartMessage();
        String expectedMessage = "Your shopping cart is empty!";

        Assert.assertEquals(actualMessage, expectedMessage,
                "Verification Failed: Product was not removed or empty cart message didn't appear after refresh!");

        Thread.sleep(2000);
    }





}
