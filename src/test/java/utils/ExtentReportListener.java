package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        // 📜 تحديد مكان حفظ التقرير واسمه
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("target/ExtentReports/ExtentReport.html");

        // 🎨 تظبيط شكل التقرير (ثيم غامق واحترافي)
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("OpenCart Automation Test Report");
        sparkReporter.config().setReportName("Regression & Functional Test Results");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // 💻 معلومات إضافية للتقرير
        extent.setSystemInfo("QA Engineer", "Maryam Saleh");
        extent.setSystemInfo("Environment", "Production / Live");
        extent.setSystemInfo("Framework", "Selenium WebDriver + TestNG");
    }

    @Override
    public void onTestStart(ITestResult result) {
        // أول ما أي تيست يبدأ، بياخد اسمه ويفتحه في التقرير
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // 🟢 لو التيست نجح، بيلونه بالأخضر في التقرير
        test.log(Status.PASS, "🎉 Test Passed Successfully!");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 🔴 لو التيست سقط (زي الـ Bug بتاع الآيفون)، بيلونه بالأحمر ويكتب السبب والإيرور بالملّي
        test.log(Status.FAIL, "🚨 Test Failed!");
        test.log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // 🟡 لو التيست حصل له Skip
        test.log(Status.SKIP, "⚠️ Test Skipped!");
    }

    @Override
    public void onFinish(ITestContext context) {
        // 💾 كتابة وحفظ التقرير النهائي بعد انتهاء كل التيستات
        if (extent != null) {
            extent.flush();
        }
    }
}
