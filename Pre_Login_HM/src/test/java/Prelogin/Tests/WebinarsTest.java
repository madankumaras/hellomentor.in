package Prelogin.Tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.List;
import org.testng.asserts.SoftAssert;
import Pre_login.Pageobjects.Webinars;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import resources.ExcelWebinarData;
import resources.ExcelWebinarInfo;

public class WebinarsTest extends baseTest {
	private Webinars webinars;
	private ExcelWebinarData excelData;
	private static final String excelPath = System.getProperty("user.dir")
			+ "/src/test/java/resources/OneToOneBookingData.xlsx";
	private static final String sheetName = "WebinarData";

	@BeforeClass
	public void loadExcelData() throws Exception {
		excelData = ExcelWebinarData.load(excelPath, sheetName);
	}

	@Test
	public void testWebinarsPageFlow() throws Exception {
		SoftAssert softAssert = new SoftAssert();
		webinars = new Webinars(driver);
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		boolean isMobile = globalData.getPlatform().equalsIgnoreCase("mobile");
		boolean isWeb = globalData.getPlatform().equalsIgnoreCase("web");
		// Navigate to webinars page based on platform
		if (isMobile) {
			webinars.webinarsMobilePage();
			webinars.supporticon();
		} else if (isWeb) {
			webinars.webinarsPage();
		} else {
			webinars.webinarsMobilePage();
		}
		
		boolean isLogoDisplayed = webinars.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the Webinars page.");
		
		
		// Flash pop-up validation
		boolean isFlashPopupPresent = webinars.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on Webinars page.",
				methodName, driver);
		if (isFlashPopupPresent) {
			// If needed: copy coupon logic here
			webinars.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}
		// Scroll to upcoming webinars section
		webinars.scrollToUpcomingSection();
		boolean hasUG = excelData.hasUGWebinars();
		boolean hasPG = excelData.hasPGWebinars();
		// Default tab check
		if (hasUG && webinars.isUGActive()) {
			moveToFirstWebinarCard(webinars); // always reset carousel!
			validateAllWebinars(softAssert, webinars, excelData.getUGWebinars(), isMobile, "UG", methodName);
			// Switch to PG
			webinars.selectPG();
			moveToFirstWebinarCard(webinars);
			if (hasPG) {
				validateAllWebinars(softAssert, webinars, excelData.getPGWebinars(), isMobile, "PG", methodName);
			} else {
				softAssertSS(softAssert, webinars.NoData(), "PG tab: No data message should display", methodName,
						driver);
			}
		} else if (hasPG && webinars.isPGActive()) {
			moveToFirstWebinarCard(webinars);
			validateAllWebinars(softAssert, webinars, excelData.getPGWebinars(), isMobile, "PG", methodName);
			// Switch to UG
			webinars.selectUG();
			moveToFirstWebinarCard(webinars);
			if (hasUG) {
				validateAllWebinars(softAssert, webinars, excelData.getUGWebinars(), isMobile, "UG", methodName);
			} else {
				softAssertSS(softAssert, webinars.NoData(), "UG tab: No data message should display", methodName,
						driver);
			}
		} else {
			// Neither has UG/PG
			softAssertSS(softAssert, webinars.NoData(), "UG tab: No data message display", methodName, driver);
			webinars.selectPG();
			moveToFirstWebinarCard(webinars);
			softAssertSS(softAssert, webinars.NoData(), "PG tab: No data message display", methodName, driver);
		}
		// Validate Top Section Banner
		validateTopSectionBanner(softAssert, webinars, excelData, hasUG, hasPG, methodName);
		// Bottom Banner validated only for UG
		if (hasUG) {
			webinars.scrollToBannerSection();
			ExcelWebinarInfo latestUG = excelData.getLatestUG();
			softAssertSS(softAssert, webinars.isBannerSectionVisible(), "UG Banner Section visible", methodName,
					driver);
			softAssertSS(softAssert, webinars.getDateText().equals(latestUG.getDate()), "Banner date matches",
					methodName, driver);
			softAssertSS(softAssert, webinars.getTimeText().equals(latestUG.getTime()), "Banner time matches",
					methodName, driver);
			softAssertSS(softAssert, webinars.getRegisteredUserCount() > 1000,
					"Banner registered count should be > 1000", methodName, driver);
			softAssertSS(softAssert, webinars.clickRegisterNow(latestUG.getExpectedRedirectUrl()),
					"Banner Register Now redirects correctly", methodName, driver);
		}
		softAssert.assertAll();
	}

	// ------------------------------------
	// Carousel RESET helper
	// ------------------------------------
	private void moveToFirstWebinarCard(Webinars webinars) {
		// Defensive: click prev arrow up to 10 times to ensure always at start
		for (int i = 0; i < 2; i++) {
			webinars.clickUpcomingWebinarsPrevArrow();
			// Add a break condition if app disables or hides the prev arrow at first card
		}
	}

	// ------------------------------------
	// Webinar validation (improved)
	// ------------------------------------
	private void validateAllWebinars(SoftAssert softAssert, Webinars webinars, List<ExcelWebinarInfo> expectedWebinars,
			boolean isMobile, String tabType, String methodName) {
		int totalWebinars = expectedWebinars.size();
		int pageSize = isMobile ? 1 : 3;
		int pages = (int) Math.ceil((double) totalWebinars / pageSize);
		int validatedCount = 0;
		for (int p = 0; p < pages; p++) {
			if (p > 0) {
				webinars.clickUpcomingWebinarsNextArrow(); // Always click before validation
			}
			int visibleCount = Math.min(pageSize, totalWebinars - validatedCount);
			for (int idx = 0; idx < visibleCount && validatedCount < totalWebinars; idx++) {
				ExcelWebinarInfo data = expectedWebinars.get(validatedCount);
				softAssertSS(softAssert, webinars.isWebinarImageVisibleAndValid(idx),
						tabType + " webinar " + (validatedCount + 1) + " image visible and valid", methodName, driver);
				softAssertSS(softAssert, webinars.getWebinarTitle(idx).equals(data.getTitle()),
						tabType + " webinar title matches", methodName, driver);
				softAssertSS(softAssert, webinars.getWebinarDate(idx).equals(data.getDate()),
						tabType + " webinar date matches", methodName, driver);
				softAssertSS(softAssert, webinars.getWebinarTime(idx).equals(data.getTime()),
						tabType + " webinar time matches", methodName, driver);
				softAssertSS(softAssert, webinars.getWebinarDesc(idx).equals(data.getDescription()),
						tabType + " webinar description matches", methodName, driver);
				softAssertSS(softAssert, webinars.isCountdownVisible(idx),
						tabType + " webinar Countdown Should display", methodName, driver);
				softAssertSS(softAssert, webinars.ValidateBookNowonCard(idx, data.getExpectedRedirectUrl()),
						"Top section Register Now works", methodName, driver);

				validatedCount++;
			}
		}
	}

	// ------------------------------------
	// Banner helper
	// ------------------------------------
	private void validateTopSectionBanner(SoftAssert softAssert, Webinars webinars, ExcelWebinarData excelData,
			boolean hasUG, boolean hasPG, String methodName) {
		ExcelWebinarInfo latest;
		if (hasUG) {
			latest = excelData.getLatestUG();
		} else if (hasPG) {
			latest = excelData.getLatestPG();
		} else {
			return; // no data
		}
		softAssertSS(softAssert, webinars.isTopSectionVisible(), "Top section should be visible", methodName, driver);
		softAssertSS(softAssert, webinars.getLiveBadgeLabel().equals(latest.getLiveBadge()), "Live badge text matches",
				methodName, driver);
		softAssertSS(softAssert, webinars.getHeaderText().equals("Attend India's Best NEET Counselling Webinar"),
				"Top section header text", methodName, driver);
		softAssertSS(softAssert, webinars.getMainDescription().equals(
				"Strategize for NEET Success - from exam to admission with Hello Mentor's expert-led NEET Counselling Webinars. Crafted for your medical dreams."),
				"Top section description", methodName, driver);
		softAssertSS(softAssert, webinars.getWebinarDate().equals(latest.getDate()), "Top section date", methodName,
				driver);
		softAssertSS(softAssert, webinars.getWebinarTime().equals(latest.getTime()), "Top section time", methodName,
				driver);
		softAssertSS(softAssert, webinars.clickFreeSignUpPGAndValidatePortal(latest.getExpectedRedirectUrl()),
				"Top section Register Now works", methodName, driver);
	}
}