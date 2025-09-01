package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.getExtentReports();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
        test.get().info("Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("✅ Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("⚠ Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();

        // Open report automatically
        String reportPath = System.getProperty("user.dir") + "/reports/AutomationReport.html";
        File htmlFile = new File(reportPath);
        if (htmlFile.exists()) {
            try {
                Desktop.getDesktop().browse(htmlFile.toURI());
                System.out.println("✅ Report opened automatically in browser: " + reportPath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("❌ Report file not found at: " + reportPath);
        }
    }
}

