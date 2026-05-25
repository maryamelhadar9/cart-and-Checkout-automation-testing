package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import java.time.Duration;

public class BaseTest {


    protected WebDriver driver;
    protected WebDriverWait wait;
    public String BASE_URL = "https://awesomeqa.com/ui/index.php?route=common/home";

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-file-chooser");


        driver = new ChromeDriver(options);
        // 2. تكبير الشاشة عشان كل العناصر تكون ظاهرة ومفيش حاجة تستخبى
        driver.manage().window().maximize();
        // 3. تجهيز الـ Wait الصريح وتحديد أقصى مدة انتظار (15 ثانية)
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(BASE_URL);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

