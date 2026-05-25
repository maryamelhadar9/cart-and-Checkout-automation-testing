package Tests.CreateOrderWithSuccessPayment;

import Pages.CheckoutPage;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class TermsAndConditionsValidationTest extends BaseTest {

    @Test
    public void verifyTermsAndConditionsAcceptanceIsRequiredAsGuest() throws InterruptedException {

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

        checkoutPage.deliveryMethodagreemnt();

        checkoutPage.clickPaymentMethodContinueWithoutAgreeing();

        String actualWarning = checkoutPage.getTermsWarningText();
        String expectedWarning = "Warning: You must agree to the Terms & Conditions!";

        Assert.assertTrue(actualWarning.contains(expectedWarning),
                "Verification Failed: System did not block the Guest checkout or showed an incorrect warning message!");

        Thread.sleep(2000);
    }





}
