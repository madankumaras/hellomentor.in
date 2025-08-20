package Prelogin.Tests;

import org.testng.annotations.Test;
import Pre_login.Pageobjects.About_Us;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import org.testng.asserts.SoftAssert;

public class AboutUsPageTest extends baseTest {

	@Test(priority = 1, groups = {"regression"})
	public void aboutUsPageEndtoEnd_Test() throws InterruptedException {

		// Test case: Verify About Us page functionality end-to-end
		String searchText = "counselling";
		String portalUrl = "portal.hellomentor.in";

		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

		About_Us aboutUsPage = new About_Us(driver);

		String platform = globalData.getPlatform();

		// ------- 1. Navigate to About Us page (web or mobile) -------
		if (platform.equalsIgnoreCase("web")) {
			// driver.get(globalData.getBaseUrl());
			aboutUsPage.AboutUs();
			Listeners.extentTest.get().pass("PASS: Should navigate to the About Us page [Web].");
		} else {
			aboutUsPage.openMobileMore();
			aboutUsPage.AboutUsMobile();
			Listeners.extentTest.get().pass("PASS: Should navigate to the About Us page [Mobile].");
		}

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = aboutUsPage.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the About Us page.");

		// ------- 3. Wait for flash popup & verify/copy/close -------
		SoftAssert softAssert = new SoftAssert();

		boolean isFlashPopupPresent = aboutUsPage.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on About Us page.",
				methodName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, aboutUsPage.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", methodName, driver);
//			softAssertSS(softAssert, aboutUsPage.isElementVisible(aboutUsPage.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", methodName, driver);
			aboutUsPage.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		// ------- 4. Header search input/suggestion flow -------
		if (platform.equalsIgnoreCase("web")) {
			aboutUsPage.searchFromHeader(searchText);
			Listeners.extentTest.get().pass("PASS: Should be able to enter search text in header [Web].");
			aboutUsPage.SearchSuggestionCheck();
			Listeners.extentTest.get().pass("PASS: Should be able to click a search suggestion [Web].");
		} else {
			aboutUsPage.searchFromMobileHeader(searchText);
			Listeners.extentTest.get().pass("PASS: Should be able to enter search text in mobile header.");
			aboutUsPage.SearchSuggestionCheck();
			Listeners.extentTest.get().pass("PASS: Should be able to click a search suggestion [Mobile].");
		}

		// ------- 5. Portal login validation -------
		boolean loginOk;
		if (platform.equalsIgnoreCase("web")) {
			loginOk = aboutUsPage.webPortalLogin(portalUrl);
		} else {
			loginOk = aboutUsPage.mobilePortalLogin(portalUrl);
		}
		hardAssertWithReport(loginOk,
				"Portal login page should be displayed and validate navigation from About Us page.");

		// ------- 6. Book Now modal scenario -------
		boolean modalFlowOk = aboutUsPage.openBookNowModalAndClose(aboutUsPage.BookNowButton, 15);
		hardAssertWithReport(modalFlowOk, "Book Now modal should appear and close correctly after clicking Book Now.");

		// ------- 7. Footer policy/helpfulness link verification -------
		hardAssertWithReport(aboutUsPage.validatePrivacyPolicy(),
				"Privacy Policy link in footer should be valid and open the correct page.");
		hardAssertWithReport(aboutUsPage.validateReferralPolicy(),
				"Referral Policy link in footer should be valid and open the correct page.");
		hardAssertWithReport(aboutUsPage.validateTermsOfServices(),
				"Terms of Services link in footer should be valid and open the correct page.");
		hardAssertWithReport(aboutUsPage.validateCancellationPolicy(),
				"Cancellation Policy link in footer should be valid and open the correct page.");
		hardAssertWithReport(aboutUsPage.validateFAQ(),
				"FAQ link in footer should be valid and open the correct page.");

		softAssert.assertAll(); // logs all soft assertion failures (with screenshots)
	}
}
