package Prelogin.Tests;

import org.testng.annotations.Test;
import Pre_login.Pageobjects.contact_us;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import org.testng.asserts.SoftAssert;

public class ContactUsPageTest extends baseTest {

	@Test(groups = { "regression" })
	public void testContactUsFormSubmission() throws Exception {
		contact_us contactPage = new contact_us(driver);
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		String platform = globalData.getPlatform();

		// -------- Navigate to Contact Us Page --------
		if ("web".equalsIgnoreCase(platform)) {
			driver.get(globalData.getBaseUrl());
			contactPage.openDesktopContactUs();
			Listeners.extentTest.get().pass("PASS: Should navigate to Contact Us page [Web].");
		} else {
			contactPage.openMobileContactUs();
			Listeners.extentTest.get().pass("PASS: Should navigate to Contact Us page [Mobile].");
		}

		SoftAssert softAssert = new SoftAssert();

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = contactPage.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the ContactUs page.");

		boolean isFlashPopupPresent = contactPage.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on contactPage.",
				methodName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, contactPage.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", methodName, driver);
//			softAssertSS(softAssert, contactPage.isElementVisible(aboutUsPage.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", methodName, driver);
			contactPage.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		// -------- UG Course: Fill and Submit --------
		if (contactPage.isUGSelected()) {
			contactPage.setName("Test User UG");
			contactPage.setPhone("1234567890");
			contactPage.setEmail("testug@example.com");
			contactPage.selectEscalation("GeneralQuery");
			contactPage.setDescription("Testing UG selection and form submission.");
			contactPage.clickSubmit();

			String buttonTextUG = contactPage.getSubmitButtonText("Success", 10);
			boolean isSuccessUG = buttonTextUG.toLowerCase().contains("success");
			softAssertSS(softAssert, isSuccessUG, "Form should submit successfully with UG selected.", methodName,
					driver);
		} else {
			throw new AssertionError("UG option should be selected by default on Contact Us page.");
		}

		// -------- PG Course: Fill and Submit --------
		contactPage.isPGSelected();
		contactPage.setName("Test User PG");
		contactPage.setPhone("9987654321");
		contactPage.setEmail("testpg@example.com");
		contactPage.selectEscalation("Escalation");
		contactPage.setDescription("Testing PG selection and form submission.");
		contactPage.clickSubmit();

		String buttonTextPG = contactPage.getSubmitButtonText("Success", 10);
		boolean isSuccessPG = buttonTextPG.toLowerCase().contains("success");
		softAssertSS(softAssert, isSuccessPG, "Form should submit successfully with PG selected.", methodName, driver);

		// -------- Final Assertions --------
		softAssert.assertAll();
	}

	@Test(priority = 4, groups = { "negative", "regression" })
	public void testContactUsFormValidationErrors() throws Exception {
		contact_us contactPage = new contact_us(driver);
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		String platform = globalData.getPlatform();

		// -------- Navigate to Contact Us Page --------
		if ("web".equalsIgnoreCase(platform)) {
			driver.get(globalData.getBaseUrl());
			contactPage.openDesktopContactUs();
			Listeners.extentTest.get().pass("PASS: Should navigate to Contact Us page [Web].");
		} else {
			contactPage.openMobileContactUs();
			Listeners.extentTest.get().pass("PASS: Should navigate to Contact Us page [Mobile].");
		}

		SoftAssert softAssert = new SoftAssert();

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = contactPage.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the ContactUs page.");

		// -------- Submit Empty Form --------
		contactPage.clickSubmit();

		softAssertSS(softAssert, !contactPage.getNameError().isEmpty(),
				"Name error message should be displayed when submitting empty form.", methodName, driver);
		softAssertSS(softAssert, !contactPage.getPhoneError().isEmpty(),
				"Phone error message should be displayed when submitting empty form.", methodName, driver);
		softAssertSS(softAssert, !contactPage.getEmailError().isEmpty(),
				"Email error message should be displayed when submitting empty form.", methodName, driver);
		softAssertSS(softAssert, !contactPage.getEscalationError().isEmpty(),
				"Escalation error message should be displayed when submitting empty form.", methodName, driver);

		// -------- Final Assertions --------
		softAssert.assertAll();

		// ------- 6. Book Now modal scenario -------
		boolean modalFlowOk = contactPage.openBookNowModalAndClose(contactPage.BookNowButton, 8);
		hardAssertWithReport(modalFlowOk, "Book Now modal should appear and close correctly after clicking Book Now.");
	}
}
