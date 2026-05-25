package Tests.AdditemToCart;

import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class OutOfStockTest extends BaseTest  {


    @Test
    public void verifyIphoneOutOfStockCannotBeAddedFromHome() throws InterruptedException {
        HomePage homePage = new HomePage(driver, wait);
        homePage.addIphoneToCartFromHome();

        String actualAlertMessage = homePage.getSuccessAlertText();

        Assert.assertFalse(actualAlertMessage.contains("Success: You have added iPhone to your shopping cart!"),
                "🚨 BUG FOUND: System allowed adding an 'Out of Stock' product (iPhone) to the cart from the Home Page and displayed a success message!");

        Thread.sleep(2000);
    }
}
