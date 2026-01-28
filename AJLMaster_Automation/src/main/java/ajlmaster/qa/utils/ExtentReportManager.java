package ajlmaster.qa.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

	private static ExtentReports extent;

	public static ExtentReports getInstance() {
		if (extent == null) {
			String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

			reporter.config().setDocumentTitle("Automation Report");
			reporter.config().setReportName("OrangeHRM Automation Test Results");
			reporter.config().setTheme(Theme.STANDARD);

			extent = new ExtentReports();
			extent.attachReporter(reporter);

			extent.setSystemInfo("Tester", "Yogesh Patil");
			extent.setSystemInfo("Environment", "QA");
		}
		return extent;
	}

}
