package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private String radioXpathTemplate = "//input[@type='radio' and @value='%s']";
    private String checkboxXpathTemplate = "//input[@type='checkbox' and @value='%s']";
    private By textInput = By.id("input-option208");
    private By selectDropdown = By.id("input-option217");
    private By textAreaInput = By.id("input-option209");
    private By dateField = By.id("input-option219");
    private By timeField = By.id("input-option221");
    private By dateTimeField = By.id("input-option220");
    private By quantityField = By.id("input-quantity");
    private By addToCartButton = By.id("button-cart");
    private By successAlert = By.cssSelector("#product-product > div.alert.alert-success.alert-dismissible");
    private By removeProductBtn = By.xpath("//button[@data-original-title='Remove']");
    private By emptyCartContent = By.xpath("//div[@id='content']/p");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void fillAllRequiredOptions(String radioValue, String checkboxValue, String selectText, String text, String textareaText, String fileName, String date, String time, String dateTime, String qty) {

        // 1. Radio
        By dynamicRadio = By.xpath("//input[@type='radio' and @value='" + radioValue + "']");
        wait.until(ExpectedConditions.elementToBeClickable(dynamicRadio)).click();

        // 2. Checkbox
        By dynamicCheckbox = By.xpath("//input[@type='checkbox' and @value='" + checkboxValue + "']");
        WebElement checkbox = driver.findElement(dynamicCheckbox);
        if (!checkbox.isSelected()) { checkbox.click(); }

        // 3. Text Input
        WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(textInput));
        textField.clear();
        textField.sendKeys(text);

        // 4. Select Dropdown
        WebElement dropdownElement = driver.findElement(selectDropdown);
        Select select = new Select(dropdownElement);
        if(selectText.equalsIgnoreCase("Blue")) {
            select.selectByVisibleText("Blue (+$3.60)");
        } else if(selectText.equalsIgnoreCase("Green")) {
            select.selectByVisibleText("Green (+$1.20)");
        } else if(selectText.equalsIgnoreCase("Yellow")) {
            select.selectByVisibleText("Yellow (+$2.40)");
        } else {
            select.selectByIndex(1);
        }

        // 5. Textarea
        WebElement textArea = driver.findElement(textAreaInput);
        textArea.clear();
        textArea.sendKeys(textareaText);


        // 6. File Upload
  File tempFile = new File(fileName);
        By uploadButtonLocator = By.xpath("//button[contains(text(),'Upload') or contains(text(),'Choose File')]");
        wait.until(ExpectedConditions.elementToBeClickable(uploadButtonLocator)).click();

        try { tempFile.createNewFile(); } catch (Exception e) { e.printStackTrace(); }
       // WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']")
       // );
        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']"))
        );
        fileInput.sendKeys(tempFile.getAbsolutePath());

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();


        //By okButtonLocator = By.xpath("//button[text()='OK']");
       // wait.until(ExpectedConditions.elementToBeClickable(okButtonLocator)).click();
       // wait.until(ExpectedConditions.invisibilityOfElementLocated(okButtonLocator));

        // 7. Date
        WebElement dateInput = driver.findElement(dateField);
        dateInput.clear();
        dateInput.sendKeys(date);

        // 8. Time
        WebElement timeInput = driver.findElement(timeField);
        timeInput.clear();
        timeInput.sendKeys(time);

        // 9. Date & Time
        WebElement dateTimeInput = driver.findElement(dateTimeField);
        dateTimeInput.clear();
        dateTimeInput.sendKeys(dateTime);

        // 10. Quantity
        WebElement qtyInput = driver.findElement(quantityField);
        qtyInput.clear();
        qtyInput.sendKeys(qty);
    }

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }

    public String getSuccessMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert)).getText();
    }
    public void removeProductFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(removeProductBtn)).click();
    }

    public String getEmptyCartMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartContent)).getText();
    }




}