package Tests.AdditemToCart;

import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class AddSingleProductTest extends BaseTest  {

    @Test
    public void verifyAddingSingleProductToCartFromHome() throws InterruptedException {

        HomePage homePage = new HomePage(driver, wait);
        homePage.addSingleProductToCart();

        String actualMessage = homePage.getSuccessAlertText();
        Assert.assertTrue(actualMessage.contains("Success: You have added MacBook to your shopping cart!"),
                "رسالة نجاح إضافة الماك بوك مظهرتش في الهوم بيج!");

        Thread.sleep(3000);
    }


}
