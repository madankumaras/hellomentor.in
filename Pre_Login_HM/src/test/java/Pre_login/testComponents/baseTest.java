package Pre_login.testComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import Pre_login.resources.GlobalData;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public abstract class baseTest {
	public WebDriver driver;
	protected Screenshot_logs Screenshot;
	protected GlobalData globalData;

	@BeforeMethod(alwaysRun = true)
	public void setUp(ITestContext context) throws Exception {
		// Store all TestNG <parameter> values as system properties (so GlobalData can
		// read them)
		context.getCurrentXmlTest().getAllParameters().forEach(System::setProperty);

		Screenshot = new Screenshot_logs();
		globalData = new GlobalData();

		String platform = globalData.getPlatform();
		String baseUrl = globalData.getBaseUrl();
		String browser = globalData.getBrowser();
		boolean isHeadless = globalData.isHeadless();

		if (platform.equalsIgnoreCase("mobile") || platform.equalsIgnoreCase("tab") && browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> deviceMetrics = new HashMap<>();
			deviceMetrics.put("width", globalData.getMobileWidth());
			deviceMetrics.put("height", globalData.getMobileHeight());
			deviceMetrics.put("pixelRatio", globalData.getMobilePixelRatio());

			Map<String, Object> mobileEmulation = new HashMap<>();
			mobileEmulation.put("deviceMetrics", deviceMetrics);
			mobileEmulation.put("userAgent", "Mozilla/5.0 (iPhone; CPU iPhone OS 13_2_3 like Mac OS X) "
					+ "AppleWebKit/605.1.15 (KHTML, like Gecko) Version/13.0.3 Mobile/15E148 Safari/604.1");

			options.setExperimentalOption("mobileEmulation", mobileEmulation);
			//options.addArguments("--force-device-scale-factor=0.75");
			if (isHeadless)
				options.addArguments("--headless=new");
			driver = new ChromeDriver(options);

		} else if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			if (isHeadless)
				options.addArguments("--headless=new");
			driver = new ChromeDriver(options);

		} else if (browser.equalsIgnoreCase("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			if (isHeadless)
				options.addArguments("--headless");
			driver = new FirefoxDriver(options);

		} else if (browser.equalsIgnoreCase("edge")) {
			EdgeOptions options = new EdgeOptions();
			if (isHeadless)
				options.addArguments("--headless=new");
			driver = new EdgeDriver(options);

		} else {
			throw new IllegalArgumentException("Browser not supported: " + browser);
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		try {
			driver.get(baseUrl);
			WebElement acceptCookiesButton = driver.findElement(By.id("accept_all"));
			acceptCookiesButton.click();
		} catch (Exception e) {
			System.out.println("Accept cookie button not found or error occurred: " + e.getMessage());
		}
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public void softAssertSS(SoftAssert softAssert, boolean condition, String message, String testCaseName,
			WebDriver driver) {
		ExtentTest test = Listeners.extentTest.get();
		if (condition) {
			test.pass("PASS: " + message);
		} else {
			try {
				String base64Screenshot = Screenshot.captureScreenshotBase64(driver);
				test.fail("FAIL: " + message,
						MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
			} catch (Exception e) {
				test.fail("FAIL: " + message + " (Screenshot failed: " + e.getMessage() + ")");
			}
			softAssert.fail(message);
		}
	}

	public void hardAssertWithReport(boolean condition, String expectation) {
		ExtentTest test = Listeners.extentTest.get();
		try {
			Assert.assertTrue(condition, expectation);
			test.pass("PASS: " + expectation);
		} catch (AssertionError e) {
			test.fail("FAIL: " + expectation + " -- actual result did not meet expectation.");
			throw e;
		}
	}
}
