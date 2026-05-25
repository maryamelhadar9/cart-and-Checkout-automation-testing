package Tests.AdditemToCart;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.HomePage;
import Pages.CartPage;
import utils.BaseTest;

public class selectingReqOptionTest extends BaseTest {


    @Test
    public void verifyAddingProductAfterSelectingRequiredOptions() throws InterruptedException {
        HomePage homePage = new HomePage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);

        homePage.clickOnAppleCinema();

        cartPage.fillAllRequiredOptions(
                "6",                                 //  Radio Value (Medium)
                "10",                                // ️  Checkbox
                "Blue",                                 //   Dropdown ValueBlue)
                "Maryam Test",                       //   Text Input
                "This is an automated test comment.", //  Textarea
                "maryam_document.txt",               //  اسم الملف اللي هيترفع
                "2026-05-18",                        //  Date
                "10:00",                             //  Time
                "2026-05-18 10:00",                  //  Date & Time
                "2"                                  // Quantity
        );


        cartPage.clickAddToCart();

        Thread.sleep(4000);

        String actualMessage = cartPage.getSuccessMessageText();
        Assert.assertTrue(actualMessage.contains("Success: You have added Apple Cinema 30\" to your shopping cart!"),
                "رسالة إضافة المنتج للسلة مظهرتش أو النص فيه حاجة غلط!");

        Thread.sleep(4000);
        Thread.sleep(4000);

    }
}