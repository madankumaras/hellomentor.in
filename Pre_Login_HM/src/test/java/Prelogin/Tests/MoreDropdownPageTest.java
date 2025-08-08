package Prelogin.Tests;

import Pre_login.Pageobjects.MoreDropdownPage;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MoreDropdownPageTest extends baseTest {

	@Test
	public void verifyMoreDropdownLinks() throws InterruptedException {
		MoreDropdownPage moreDropdownPage = new MoreDropdownPage(driver);
		String platform = globalData.getPlatform();
		SoftAssert softAssert = new SoftAssert();

		String testCaseName = Thread.currentThread().getStackTrace()[1].getMethodName();

		boolean isFlashPopupPresent = moreDropdownPage.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on About Us page.",
				testCaseName, driver);

		if (isFlashPopupPresent) {
			softAssertSS(softAssert, moreDropdownPage.clickToCopyPopupCouponCode(),
					"Should be able to click the coupon code in the popup.", testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.isElementVisible(moreDropdownPage.copiedToast),
					"Copied toast should be visible after clicking coupon code.", testCaseName, driver);
			moreDropdownPage.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		if (platform.equalsIgnoreCase("web")) {
			// Open More dropdown on web
			moreDropdownPage.clickMoreDropdown();
			Listeners.extentTest.get().pass("Clicked More dropdown on Web");

			// Validate each More dropdown link using softAssertSS for screenshot on failure
			softAssertSS(softAssert, moreDropdownPage.openPGSeminarsAndValidate(), "PG Seminars link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openUGSeminarsAndValidate(), "UG Seminars link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openUKPathwayAndValidate(), "UK Pathway link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openNewsAndBlogsAndValidate(), "News & Blogs link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openReferAndEarnAndValidate(), "Refer And Earn link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openMbbsAbroadAndValidate(), "MBBS Abroad link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openPartnershipAndValidate(), "Partnership link validation",
					testCaseName, driver);
			softAssertSS(softAssert, moreDropdownPage.openCareersAndValidate(), "Careers link validation", testCaseName,
					driver);

		} else {
			// Open More menu on mobile
//            moreDropdownPage.openMobileMore();
//            Listeners.extentTest.get().pass("Opened More menu on Mobile");

			// Validate links on mobile More dropdown
			// Validate More dropdown links - wrappers reopen menu before each validation
			softAssertSS(softAssert, moreDropdownPage.openMobileUKPathwayAndValidateWithMenu(),
					"Mobile UK Pathway link validation", testCaseName, driver);

			softAssertSS(softAssert, moreDropdownPage.openMobileMbbsAbroadAndValidateWithMenu(),
					"Mobile MBBS Abroad link validation", testCaseName, driver);

			softAssertSS(softAssert, moreDropdownPage.openMobileReferAndEarnAndValidateWithMenu(),
					"Mobile Refer & Earn link validation", testCaseName, driver);

			softAssertSS(softAssert, moreDropdownPage.openMobilePartnershipAndValidateWithMenu(),
					"Mobile Partnership link validation", testCaseName, driver);

			softAssertSS(softAssert, moreDropdownPage.openMobileCareersAndValidateWithMenu(),
					"Mobile Careers link validation", testCaseName, driver);

			// Validate Events submenu links (with menu reopening inside wrapper)
			softAssertSS(softAssert, moreDropdownPage.openMobilePGSeminarsAndValidateViaEvents(),
					"Mobile PG Seminars link validation via Events submenu", testCaseName, driver);

			softAssertSS(softAssert, moreDropdownPage.openMobileUGSeminarsAndValidateViaEvents(),
					"Mobile UG Seminars link validation via Events submenu", testCaseName, driver);

//            // Open hamburger menu icon for News & Blogs validation
			moreDropdownPage.openmobileMenuIcon();
			Listeners.extentTest.get().pass("Clicked Mobile Menu Icon");

			softAssertSS(softAssert, moreDropdownPage.openMobileNewsAndBlogsAndValidateWithMenu(),
					"Mobile News & Blogs link validation", testCaseName, driver);

			softAssert.assertAll(); // Report all soft assertion failures with screenshots
		}
	}
}
