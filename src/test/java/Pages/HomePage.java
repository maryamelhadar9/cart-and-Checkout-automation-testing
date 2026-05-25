package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

    public class HomePage {
        private WebDriver driver;
        private WebDriverWait wait;

        // (Locators)
        private By searchBox = By.name("search");
        private By searchButton = By.cssSelector(".btn-default.btn-lg");
        private By addToCartButton = By.xpath("//span[text()='Add to Cart']");
        private By checkoutLink = By.linkText("Checkout");
        private By appleCinemaProduct = By.partialLinkText("Apple Cinema");
       // private By macbookTitle = By.xpath("//div[@class='product-thumb']//a[contains(@href, 'product_id=43')]");
        private By macbookAddToCartBtn = By.xpath("//div[div[a[contains(@href, 'product_id=43')]]]//button[contains(@onclick, 'cart.add')]");
        private By successAlert = By.cssSelector(".alert-success");
        private By iphoneAddToCartBtn = By.xpath("//button[contains(@onclick, '40')]");

        //  Constructor
        public HomePage(WebDriver driver, WebDriverWait wait) {
            this.driver = driver;
            this.wait = wait;
        }


        public void searchForProduct(String productName) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys(productName);
            driver.findElement(searchButton).click();
        }


        public void addProductToCart() {
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        }

        public void goToCheckoutPage() {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutLink)).click();
        }

      /*  public void clickOnAppleCinema() {
            wait.until(ExpectedConditions.elementToBeClickable(appleCinemaProduct)).click();
        } */

        public void clickOnAppleCinema() {
            // 1. هنستنى لحد ما المنتج يبقى موجود في الـ HTML بتاع الصفحة
            WebElement productElement = wait.until(ExpectedConditions.presenceOfElementLocated(appleCinemaProduct));

            // 2. سكرول سحري في الهوم بيج ينزل بالراحة لحد ما المنتج يجي في نص الشاشة
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productElement);

            // ثانية واحدة أمان عشان السكرول يخلص والصفحة تثبت
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

            // 3. نضغط على المنتج ونحن في كامل الأمان!
            wait.until(ExpectedConditions.elementToBeClickable(appleCinemaProduct)).click();
        }


        /**
         * 📜 ميثود جديدة: بتضغط على زرار الـ Add to Cart لمنتج الماك بوك مباشرة
         */
        public void addSingleProductToCart() {
            // الانتظار الذكي لحد ما الزرار يكون قابل للضغط، وبعدين كليك علطول
            wait.until(ExpectedConditions.elementToBeClickable(macbookAddToCartBtn)).click();
        }

        /**
         * 📜 ميثود جديدة: بتجيب نص رسالة النجاح الخضراء بعد الإضافة للتأكد منها
         */
        public String getSuccessAlertText() {
            // الانتظار لحد ما رسالة النجاح تظهر على الشاشة وناخد النص بتاعها
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert)).getText();
        }

        /**
         * 📱 ميثود جديدة: بتضغط مباشرة على زرار الـ Add to Cart للآيفون من الهوم بيج
         */
        public void addIphoneToCartFromHome() {
            wait.until(ExpectedConditions.elementToBeClickable(iphoneAddToCartBtn)).click();
        }

    }

