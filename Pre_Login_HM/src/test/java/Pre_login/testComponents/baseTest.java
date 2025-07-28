package Pre_login.testComponents;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import Pre_login.resources.GlobalData;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.FileUtils;

public abstract class baseTest {
	protected WebDriver driver;
	protected GlobalData globalData;

	@BeforeClass(alwaysRun = true)
	public void setUp() throws Exception {
		// Load global settings from properties file
		globalData = new GlobalData();
		String platform = globalData.getPlatform();
		String baseUrl = globalData.getBaseUrl();

		ChromeOptions options = new ChromeOptions();

		if (platform.equalsIgnoreCase("mobile")) {
			// Prepare mobile device emulation via CDP
			Map<String, Object> deviceMetrics = new HashMap<>();
			deviceMetrics.put("width", globalData.getMobileWidth());
			deviceMetrics.put("height", globalData.getMobileHeight());
			deviceMetrics.put("pixelRatio", globalData.getMobilePixelRatio());

			Map<String, Object> mobileEmulation = new HashMap<>();
			mobileEmulation.put("deviceMetrics", deviceMetrics);
			mobileEmulation.put("userAgent", "Mozilla/5.0 (iPhone; CPU iPhone OS 13_2_3 like Mac OS X) "
					+ "AppleWebKit/605.1.15 (KHTML, like Gecko) Version/13.0.3 Mobile/15E148 Safari/604.1");

			options.setExperimentalOption("mobileEmulation", mobileEmulation);
		}

		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(baseUrl);
	}

	@AfterMethod(alwaysRun = true)
	public void addDiagnosticsOnFailure(ITestResult result) {
		// Only on failure: get screenshot and logs
		if (ITestResult.FAILURE == result.getStatus() && driver != null) {
			// Screenshot handling
			try {
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);
				String destPath = "target/screenshots/" + result.getName() + ".png";
				File dest = new File(destPath);
				FileUtils.copyFile(src, dest);
				System.out.println("Screenshot saved: " + destPath);
				// (Add to your report here if integrating ExtentReports)
			} catch (IOException e) {
				System.out.println("Screenshot capture failed: " + e.getMessage());
			}
			// Capture browser logs (if Chrome)
			try {
				List<LogEntry> logEntries = driver.manage().logs().get(LogType.BROWSER).getAll();
				for (LogEntry entry : logEntries) {
					System.out.println("Console: " + entry.getMessage());
					// (Add these logs to report as needed)
				}
			} catch (Exception e) {
				System.out.println("Log capture failed: " + e.getMessage());
			}
		}
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
