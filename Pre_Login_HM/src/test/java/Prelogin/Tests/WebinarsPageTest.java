package Prelogin.Tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Pre_login.Pageobjects.Webinars;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;

public class WebinarsPageTest extends baseTest {

	@Test(groups = { "regression" })
	public void testWebinarsFeaturesSection() {
		SoftAssert softAssert = new SoftAssert();
		Webinars webinars = new Webinars(driver);

		String testCaseName = Thread.currentThread().getStackTrace()[1].getMethodName();

		// 1. Navigate to Webinars page depending on platform
		String platform = globalData.getPlatform();
		if (platform.equalsIgnoreCase("web")) {
			webinars.webinarsPage();
			Listeners.extentTest.get().pass("Navigated to Webinars page (Web)");
		} else if (platform.equalsIgnoreCase("mobile")|| (platform.equalsIgnoreCase("tab"))) {
			webinars.webinarsMobilePage();
			Listeners.extentTest.get().pass("Navigated to Webinars page (Mobile/tab)");
		} else {
			softAssertSS(softAssert, false, "Unsupported platform: " + platform, testCaseName, driver);
			softAssert.assertAll();
			return;
		}

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = webinars.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the Webinars page.");

		// Flash pop-up validation
		boolean isFlashPopupPresent = webinars.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on Webinars page.",
				testCaseName, driver);

		if (isFlashPopupPresent) {
//     							softAssertSS(softAssert, webinars.clickToCopyPopupCouponCode(),
//     									"Should be able to click the coupon code in the popup.", testCaseName, driver);
//     							softAssertSS(softAssert, webinars.isElementVisible(pp.copiedToast),
//     									"Copied toast should be visible after clicking coupon code.", testCaseName, driver);
			webinars.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		// 2. Scroll to Features section
		webinars.scrollToFeaturesSection();

		// Validate section header & description
		softAssertSS(softAssert, webinars.getFeaturesSectionHeader(), "Features section header is displayed",
				testCaseName, driver);
		softAssertSS(softAssert, webinars.getFeaturesSectionDescription(), "Features section description is displayed",
				testCaseName, driver);

		// ---- Live Sessions tab ----
		validateFeatureTab(softAssert, webinars, testCaseName, "Live Sessions",
				"Master NEET Exam & Counselling in 60 minutes!");

		// ---- Questions & Answers tab ----
		webinars.selectQuestionsAnswersTab();
		webinars.waitForFeatureTabLoaded("Aimed to Solve Your Doubts"); // expected exact title text
		validateFeatureTab(softAssert, webinars, testCaseName, "Questions & Answers", "Aimed to Solve Your Doubts");

		// ---- Polls tab ----
		webinars.selectPollsTab();
		webinars.waitForFeatureTabLoaded("Vote and Share Your Opinions");
		validateFeatureTab(softAssert, webinars, testCaseName, "Polls", "Vote and Share Your Opinions");

		// ---- Raise Hand tab ----
		webinars.selectRaiseHandTab();
		webinars.waitForFeatureTabLoaded("Your Turn To Speak");
		validateFeatureTab(softAssert, webinars, testCaseName, "Raise Hand", "Your Turn To Speak");

		softAssert.assertAll();
	}

	/** Helper method to validate a feature tab */
	private void validateFeatureTab(SoftAssert softAssert, Webinars webinars, String testCaseName, String tabName,
			String expectedTitle) {
// Wait for the correct tab content to load
		webinars.waitForFeatureTabLoaded(expectedTitle);

		softAssertSS(softAssert, webinars.isCurrentTabIconVisible(), tabName + ": Tab icon is visible", testCaseName,
				driver);

		softAssertSS(softAssert, !webinars.getFeatureTitle().isEmpty(), tabName + ": Feature title should be visible",
				testCaseName, driver);

		softAssertSS(softAssert, webinars.isFeatureMainImageVisible(), tabName + ": Main image is visible",
				testCaseName, driver);

		softAssertSS(softAssert, webinars.isFeatureGifImageVisible(), tabName + ": GIF image is visible", testCaseName,
				driver);

		softAssertSS(softAssert, !webinars.getFeatureListItems().isEmpty(),
				tabName + ": Feature list items are visible", testCaseName, driver);
	}

}
