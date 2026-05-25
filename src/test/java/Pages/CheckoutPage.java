package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    private WebDriverWait wait;


    private By guestCheckbox = By.xpath("//input[@value='guest']");
    private By checkoutOptionsContinueBtn = By.id("button-account");
    private By firstNameField = By.id("input-payment-firstname");
    private By lastNameField = By.id("input-payment-lastname");
    private By emailField = By.id("input-payment-email");
    private By telephoneField = By.id("input-payment-telephone");
    private By addressField = By.id("input-payment-address-1");
    private By cityField = By.id("input-payment-city");
    private By postCodeField = By.id("input-payment-postcode");
    private By countryDropdown = By.id("input-payment-country");
    private By regionDropdown = By.id("input-payment-zone");
    private By billingContinueBtn = By.id("button-guest");
    private By deliveryMethodContinueBtn = By.id("button-shipping-method");
    private By termsCheckbox = By.name("agree");
    private By paymentMethodContinueBtn = By.id("button-payment-method");
    private By confirmOrderBtn = By.id("button-confirm");
   // private By successHeader = By.cssSelector("#content > h1");
  //  private By successText = By.cssSelector("#content > p:nth-child(2)");
   private By successHeader = By.xpath("//h1[text()='Your order has been placed!']");
    private By successText = By.xpath("//p[contains(text(),'Your order has been successfully processed!')]");
    private By termsWarningAlert = By.cssSelector(".alert-danger");
    private By quantityInput = By.xpath("//div[@class='input-group btn-block']/input");
    private By updateBtn = By.xpath("//button[@data-original-title='Update']");
    private By stockWarningAlert = By.cssSelector(".alert-danger");
    private By checkoutBtn = By.linkText("Checkout");
    private By shoppingCartLink = By.linkText("Shopping Cart");


     //public void CheckRadio (){  driver.findElement(guestCheckbox).click();  }
    //public void Continuebtnaccount (){  driver.findElement(checkoutOptionsContinueBtn).click();  }

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }


    //public CheckoutPage(WebDriver driver) {
     //   this.driver = driver;
   // }

    public void selectGuestCheckoutAndContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(guestCheckbox)).click();
        driver.findElement(checkoutOptionsContinueBtn).click();
    }

    public void fillBillingDetails(String fName, String lName, String email, String phone, String address, String city, String zip, String countryName, String regionName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(telephoneField).sendKeys(phone);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(postCodeField).sendKeys(zip);

        //  Country Dropdown
        WebElement countryElement = driver.findElement(countryDropdown);
        Select selectCountry = new Select(countryElement);
        selectCountry.selectByVisibleText(countryName);

        // استراحة صغيرة لحد ما المحافظات تعمل لود بناءً على البلد
        wait.until(ExpectedConditions.elementToBeClickable(regionDropdown));

        //  Region Dropdown
        WebElement regionElement = driver.findElement(regionDropdown);
        Select selectRegion = new Select(regionElement);
        selectRegion.selectByVisibleText(regionName);

        // button
        driver.findElement(billingContinueBtn).click();
    }


    public void completeCheckoutSteps() {
        wait.until(ExpectedConditions.elementToBeClickable(deliveryMethodContinueBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox)).click();
        driver.findElement(paymentMethodContinueBtn).click();
    }


    public void clickConfirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderBtn)).click();
    }

    /* public String getSuccessHeaderMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader));
        return driver.findElement(successHeader).getText();
    }

    public String getSuccessParagraphMessage() {
        return driver.findElement(successText).getText();
    }
*/
    public boolean isOrderHeaderDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader)).isDisplayed();
    }

    public boolean isOrderTextDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successText)).isDisplayed();
    }

    public void deliveryMethodagreemnt() {
        wait.until(ExpectedConditions.elementToBeClickable(deliveryMethodContinueBtn)).click();
    }


    public void clickPaymentMethodContinueWithoutAgreeing() {
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinueBtn)).click();
    }


    public String getTermsWarningText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(termsWarningAlert)).getText();
    }

    public void updateProductQuantity(String qty) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(quantityInput)).clear();
        driver.findElement(quantityInput).sendKeys(qty);
        driver.findElement(updateBtn).click();
    }

    public String getStockWarningText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stockWarningAlert)).getText();
    }


    public void clickOnCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }

    public void goToShoppingCart() {
        wait.until(ExpectedConditions.elementToBeClickable(shoppingCartLink)).click();
    }





}
