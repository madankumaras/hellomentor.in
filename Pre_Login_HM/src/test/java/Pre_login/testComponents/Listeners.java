package Pre_login.testComponents;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.openqa.selenium.WebDriver;
import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import Pre_login.resources.TestReport;

public class Listeners extends baseTest implements ITestListener, IAnnotationTransformer {

	ExtentReports extent = TestReport.getReportObject();
	public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	private Screenshot_logs screenshotHelper = new Screenshot_logs();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest test = extentTest.get();
		test.fail(result.getThrowable());

		WebDriver driver = null;
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			test.warning("Could not obtain WebDriver: " + e.getMessage());
		}

		if (driver != null) {
			// Screenshot using the separate Screenshot_logs class
			try {
				// Capture Base64 screenshot
				String base64Screenshot = screenshotHelper.captureScreenshotBase64(driver);

				// Attach screenshot to extent report using MediaEntityBuilder
				test.fail(MediaEntityBuilder
						.createScreenCaptureFromBase64String(base64Screenshot, result.getMethod().getMethodName())
						.build());

			} catch (Exception e) {
				test.warning("Screenshot capture failed: " + e.getMessage());
			}

			// Console logs using the separate Screenshot_logs class
			String logs = screenshotHelper.getBrowserConsoleLogs(driver);
			if (!logs.isEmpty()) {
				test.info("<details><summary>Console Logs</summary><pre>" + logs + "</pre></details>");
			}
		} else {
			test.warning("Driver was null. Screenshot and log not captured.");
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "Test Skipped");
		System.out.println("❗ SKIPPED: " + result.getMethod().getMethodName() + " → Reason: " + result.getThrowable());
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

	// Automatic retry setup (global for all tests)
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(Pre_login.testComponents.retryAnalyzer.class);
	}
}