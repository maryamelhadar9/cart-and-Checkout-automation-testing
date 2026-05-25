package Tests.CreateOrderWithSuccessPayment;

import Pages.CheckoutPage;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class OrderPlacementTest extends BaseTest {

@Test
    public void testSuccessfulOrderPlacementAsGuest() throws InterruptedException {

        HomePage homePage = new HomePage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);


        homePage.searchForProduct("HTC Touch HD");
        homePage.addProductToCart();
        homePage.goToCheckoutPage();

        checkoutPage.selectGuestCheckoutAndContinue();
        checkoutPage.fillBillingDetails(
                "Maryam", "Saleh", "maryam.test@example.com",
                "0123456789", "123 Test Street", "Mansourah", "11511",
                "Egypt", "Ad Daqahliyah"
        );

        checkoutPage.completeCheckoutSteps();
        checkoutPage.clickConfirmOrder();

        String expectedHeader = "Your order has been placed!";
        String expectedBodyText = "Your order has been successfully processed!";

        //Assert.assertEquals(checkoutPage.getSuccessHeaderMessage(), expectedHeader, "العنوان الرئيسي غير صحيح!");
        //Assert.assertTrue(checkoutPage.getSuccessParagraphMessage().contains(expectedBodyText), "رسالة النجاح لم تظهر!");

    Assert.assertTrue(checkoutPage.isOrderHeaderDisplayed(), "العنوان الرئيسي لنجاح الأوردر مظهرش!");
    Assert.assertTrue(checkoutPage.isOrderTextDisplayed(), "رسالة النجاح الحقيقية مظهرش!");


    Thread.sleep(4000);
}



    }






