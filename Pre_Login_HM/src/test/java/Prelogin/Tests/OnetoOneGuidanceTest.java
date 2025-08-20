package Prelogin.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import Pre_login.Pageobjects.OnetoOneGuidance;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import org.testng.asserts.SoftAssert;

public class OnetoOneGuidanceTest extends baseTest {

	String portalUrl = "portal.hellomentor.in";

	@Test(groups = { "regression" })
	public void verifyOnetoOneGuidancePage() throws InterruptedException {
		SoftAssert softAssert = new SoftAssert();
		String platform = globalData.getPlatform();
		String testCaseName = Thread.currentThread().getStackTrace()[1].getMethodName();

		OnetoOneGuidance oneToOne = new OnetoOneGuidance(driver);

		// Step 1: Navigate to One-to-One guidance page
		oneToOne.OnetoOnePage();
		Listeners.extentTest.get().pass("Navigated to One-to-One NEET Guidance page");

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = oneToOne.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the OnetoOneGuidance Page.");

		// ------- 6. Book Now modal scenario -------
		boolean modalFlowOk = oneToOne.openBookNowModalAndClose(oneToOne.bookNowbtn(), 15);
		hardAssertWithReport(modalFlowOk, "Book Now modal should appear and close correctly after clicking Book Now.");

		// Step 2: Validate portal login from main page
		softAssertSS(softAssert, oneToOne.webPortalLogin(portalUrl), "Validated portal login", testCaseName, driver);

		boolean isFlashPopupPresent = oneToOne.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent,
				"Flash popup should appear after about 15 sec on OnetoOneGuidance Page.", testCaseName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, oneToOne.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", testCaseName, driver);
//			softAssertSS(softAssert, oneToOne.isElementVisible(oneToOne.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", testCaseName, driver);
			oneToOne.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}
		if (platform.equalsIgnoreCase("mobile") || platform.equalsIgnoreCase("tab")) {
			oneToOne.supporticon();
		}

		// Step 3: Get and validate card titles
		try {
			var cardTitles = oneToOne.getCardTitles();
			boolean hasCards = (cardTitles != null && !cardTitles.isEmpty());
			softAssertSS(softAssert, hasCards,
					"Card titles displayed: " + (hasCards ? cardTitles.toString() : "No cards found"), testCaseName,
					driver);
			Listeners.extentTest.get().info("Found card titles: " + cardTitles);
		} catch (Exception e) {
			AssertJUnit.fail("Failed to get card titles: " + e.getMessage());
			AssertJUnit.fail("Exception retrieving card titles: " + e.getMessage());
		}

		// Step 4: Validate portal login again via getStartedBtn link
		softAssertSS(softAssert, oneToOne.PortalLogin(portalUrl), "Validated portal login", testCaseName, driver);

		// Step 5: Validate 11th section visible
		softAssertSS(softAssert, oneToOne.eleventhSection(), "11th section is displayed", testCaseName, driver);

		// ------- 6. Book Now modal scenario -------
		boolean modalFlow = oneToOne.openBookNowModalAndClose(oneToOne.Booknow(), 15);
		hardAssertWithReport(modalFlow, "Book Now modal should appear and close correctly after clicking Book Now.");

		// Step 6: Validate webinar banner section visibility
		softAssertSS(softAssert, oneToOne.isWebinarBannerSectionVisible(), "Webinar banner section is visible",
				testCaseName, driver);

		// Step 7: Validate webinar banner contents
		String heading = oneToOne.getSessionForHeadingText();
		softAssertSS(softAssert, heading != null && !heading.trim().isEmpty(),
				"Webinar banner heading text: " + heading, testCaseName, driver);

		String priceText = oneToOne.getFloatingPriceText();
		softAssertSS(softAssert, priceText != null && !priceText.trim().isEmpty(), "Floating price text: " + priceText,
				testCaseName, driver);

		if ("web".equalsIgnoreCase(platform)) {
			String availableViaText = oneToOne.getAvailableViaText();
			softAssertSS(softAssert, availableViaText != null && !availableViaText.trim().isEmpty(),
					"Available via label text: " + availableViaText, testCaseName, driver);

			softAssertSS(softAssert, oneToOne.isAvailableViaIconVisible(), "Available via icon is visible",
					testCaseName, driver);
		}
		String registeredCount = oneToOne.getRegisteredCount();
		softAssertSS(softAssert, registeredCount != null && !registeredCount.trim().isEmpty(),
				"Registered count: " + registeredCount, testCaseName, driver);

		boolean countInRange = false;
		// Get the registered count text
		String registeredCountText = oneToOne.getRegisteredCount();
		try {
			// Remove commas/spaces and parse to integer
			int count = Integer.parseInt(registeredCountText.replaceAll("[^0-9]", ""));
			countInRange = (count > 1000 && count < 8000);

			softAssertSS(softAssert, countInRange, "Registered count (" + count + ") is between 1000 and 8000",
					testCaseName, driver);

			Listeners.extentTest.get().info("Registered count validated: " + count);

		} catch (NumberFormatException e) {
			softAssertSS(softAssert, false, "Registered count not a valid number: " + registeredCountText, testCaseName,
					driver);
			AssertJUnit.fail("Unable to parse Registered Count: " + e.getMessage());
		}

		// Step 8: Click banner 'Book Now'

		boolean bannerBooknow = oneToOne.openBookNowModalAndClose(oneToOne.BannerBookNow(), 15);
		hardAssertWithReport(bannerBooknow,
				"Banner Book Now modal should appear and close correctly after clicking Book Now.");

		String bookedLabelText = oneToOne.getBookedLabelText();
		softAssertSS(softAssert, bookedLabelText != null && !bookedLabelText.trim().isEmpty(),
				"Booked label text: " + bookedLabelText, testCaseName, driver);

		// Final Assertions
		softAssert.assertAll();
	}
}
