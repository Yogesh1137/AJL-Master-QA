package ajlmaster.qa.utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ajlmaster.qa.base.BaseSetup;

public class TestListener implements ITestListener {

	ExtentReports extent = ExtentReportManager.getInstance();
	ExtentTest test;

	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
	}

	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "✅ Test Passed: " + result.getName());
	}

	public void onTestFailure(ITestResult result) {

		test.log(Status.FAIL, "❌ Test Failed: " + result.getName());
		test.log(Status.FAIL, result.getThrowable());

		Object testClass = result.getInstance();
		WebDriver driver = ((BaseSetup) testClass).getDriver();

		String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());

		test.addScreenCaptureFromPath(screenshotPath);
	}

	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "⚠️ Test Skipped: " + result.getName());
	}

	public void onFinish(ITestContext context) {
		extent.flush();

	}

}
