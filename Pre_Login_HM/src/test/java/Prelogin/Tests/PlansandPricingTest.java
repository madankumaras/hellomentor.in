package Prelogin.Tests;

import org.testng.annotations.Test;
import Pre_login.Pageobjects.PlansandPricing;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class PlansandPricingTest extends baseTest {

	String portalUrl = "portal.hellomentor.in";

	@Test(groups = { "regression" })
	public void verifyPlansandPricingPage() throws InterruptedException {
		PlansandPricing pp = new PlansandPricing(driver);
		SoftAssert softAssert = new SoftAssert();
		String testCaseName = Thread.currentThread().getStackTrace()[1].getMethodName();

		String platform = globalData.getPlatform();

		if (platform.equalsIgnoreCase("web") || platform.equalsIgnoreCase("tab")) {

			// --- Navigation step depends on platform ---
			if (platform.equalsIgnoreCase("web")) {
				pp.goToPlansandPricingPage();
				Listeners.extentTest.get().pass("Navigated to Plans & Pricing page (Web)");
			} else { // platform = tab
				pp.goToPlansandPricingPageMobile();
				Listeners.extentTest.get().pass("Navigated to Plans & Pricing page (Tab)");
			}
//			// --- WEB FLOW ---
//			pp.goToPlansandPricingPage();
//			Listeners.extentTest.get().pass("Navigated to Plans & Pricing page (Web)");

			// PG SECTION
			softAssertSS(softAssert, pp.isPGActive(), "PG section active by default", testCaseName, driver);
			logPlansData(pp, softAssert, testCaseName, "PG");

			// Validate PG buttons
			softAssertSS(softAssert, pp.clickFreeSignUpPGAndValidatePortal(portalUrl),
					"PG Free plan sign-up navigates to Portal", testCaseName, driver);
			softAssertSS(softAssert, pp.clickExploreBuyNowPGAndValidatePortal(portalUrl),
					"PG Explore plan Buy Now navigates to Portal", testCaseName, driver);
			softAssertSS(softAssert, pp.clickAchieveBuyNowPGAndValidatePortal(portalUrl),
					"PG Achieve plan Buy Now navigates to Portal", testCaseName, driver);

			// ------- 2. Logo verification -------
			boolean isLogoDisplayed = pp.isLogoDisplayed();
			hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the Plans and Pricing page.");

			// Flash pop-up validation
			boolean isFlashPopupPresent = pp.waitForFlashPopupToAppear(20);
			softAssertSS(softAssert, isFlashPopupPresent,
					"Flash popup should appear after about 15 sec on Plans and Pricing page.", testCaseName, driver);

			if (isFlashPopupPresent) {
//							softAssertSS(softAssert, pp.clickToCopyPopupCouponCode(),
//									"Should be able to click the coupon code in the popup.", testCaseName, driver);
//							softAssertSS(softAssert, pp.isElementVisible(pp.copiedToast),
//									"Copied toast should be visible after clicking coupon code.", testCaseName, driver);
				pp.closeFlashPopup();
				Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
			} else {
				Listeners.extentTest.get().info(
						"INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
			}

			// Fetch actual prices for PG
			List<String> pgPrices = pp.getPlanPrices();

			// Validate exact match with expected values
			softAssertSS(softAssert, pgPrices.get(0).equals(globalData.getPGFreePrice()),
					"PG Free price match. Expected: " + globalData.getPGFreePrice() + " | Actual: " + pgPrices.get(0),
					testCaseName, driver);

			softAssertSS(softAssert, pgPrices.get(1).equals(globalData.getPGExplorePrice()),
					"PG Explore price match. Expected: " + globalData.getPGExplorePrice() + " | Actual: "
							+ pgPrices.get(1),
					testCaseName, driver);

			softAssertSS(softAssert, pgPrices.get(2).equals(globalData.getPGAchievePrice()),
					"PG Achieve price match. Expected: " + globalData.getPGAchievePrice() + " | Actual: "
							+ pgPrices.get(2),
					testCaseName, driver);

			// Validate PG modals for each plan index
			validatePlanModals(pp, softAssert, testCaseName);

			// UG SECTION
			pp.selectUG();
			Listeners.extentTest.get().pass("Switched to UG plans");
			logPlansData(pp, softAssert, testCaseName, "UG");

			// Fetch actual prices for UG
			List<String> ugPrices = pp.getPlanPrices();

			// Validate exact match with expected values
			softAssertSS(softAssert, ugPrices.get(0).equals(globalData.getUGFreePrice()),
					"UG Free price match. Expected: " + globalData.getUGFreePrice() + " | Actual: " + ugPrices.get(0),
					testCaseName, driver);

			softAssertSS(softAssert, ugPrices.get(1).equals(globalData.getUGExplorePrice()),
					"UG Explore price match. Expected: " + globalData.getUGExplorePrice() + " | Actual: "
							+ ugPrices.get(1),
					testCaseName, driver);

			String expected = globalData.getUGAchievePrice().trim().replaceAll("\\s+", " ");
			String actual = ugPrices.get(2).trim().replaceAll("\\s+", " ");

			softAssertSS(softAssert, actual.equals(expected),
					"UG Achieve price match. Expected: " + expected + " | Actual: " + actual, testCaseName, driver);

			// UG extra validations
			String couponCode = pp.getPlanCouponCode();
			softAssertSS(softAssert, couponCode != null && !couponCode.isEmpty(), "UG plan coupon code: " + couponCode,
					testCaseName, driver);

			List<String> couponPrices = pp.getCouponPrices();
			softAssertSS(softAssert, couponPrices != null && !couponPrices.isEmpty(),
					"UG coupon prices: " + couponPrices, testCaseName, driver);

			softAssertSS(softAssert, pp.clickToCopyPopupCouponCode(), "UG coupon copied successfully", testCaseName,
					driver);
			softAssertSS(softAssert, pp.isElementVisible(pp.copiedToast),
					"Copied toast should be visible after clicking coupon code.", testCaseName, driver);

			// UG buttons
			softAssertSS(softAssert, pp.clickFreeSignUpUGAndValidatePortal(portalUrl),
					"UG Free plan sign-up navigates to Portal", testCaseName, driver);
			softAssertSS(softAssert, pp.clickExploreBuyNowUGAndValidatePortal(portalUrl),
					"UG Explore plan Buy Now navigates to Portal", testCaseName, driver);
			softAssertSS(softAssert, pp.clickAchieveBuyNowUGAndValidatePortal(portalUrl),
					"UG Achieve plan Buy Now navigates to Portal", testCaseName, driver);

			// UG modals
			validatePlanModals(pp, softAssert, testCaseName);

		} else if (platform.equalsIgnoreCase("mobile")) {
			// --- MOBILE FLOW ---

			pp.goToPlansandPricingPageMobile();
			Listeners.extentTest.get().pass("Navigated to Plans & Pricing page (Mobile)");

			// ==== PG PLANS mobile ====
			softAssertSS(softAssert, pp.isPGActive(), "PG section active by default", testCaseName, driver);
			logPlansData(pp, softAssert, testCaseName, "PG");

			pp.supporticon();

			// ------- 2. Logo verification -------
			boolean isLogoDisplayed = pp.isLogoDisplayed();
			hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the About Us page.");

			// Flash pop-up validation
			boolean isFlashPopupPresent = pp.waitForFlashPopupToAppear(20);
			softAssertSS(softAssert, isFlashPopupPresent,
					"Flash popup should appear after about 15 sec on Plans and Pricing page.", testCaseName, driver);

			if (isFlashPopupPresent) {
//		 				softAssertSS(softAssert, pp.clickToCopyPopupCouponCode(),
//		 						"Should be able to click the coupon code in the popup.", testCaseName, driver);
//		 				softAssertSS(softAssert, pp.isElementVisible(pp.copiedToast),
//		 						"Copied toast should be visible after clicking coupon code.", testCaseName, driver);
				pp.closeFlashPopup();
				Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
			} else {
				Listeners.extentTest.get().info(
						"INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
			}

			// PG Mobile Section

			validateMobilePlanCard(pp, softAssert, testCaseName, "PG", 0, globalData.getPGFreePrice());
			validateMobilePlanCard(pp, softAssert, testCaseName, "PG", 1, globalData.getPGExplorePrice());
			validateMobilePlanCard(pp, softAssert, testCaseName, "PG", 2, globalData.getPGAchievePrice());

			// UG Mobile Section
			pp.selectUG();
			validateMobilePlanCard(pp, softAssert, testCaseName, "UG", 0, globalData.getUGFreePrice());
			validateMobilePlanCard(pp, softAssert, testCaseName, "UG", 1, globalData.getUGExplorePrice());
			validateMobilePlanCard(pp, softAssert, testCaseName, "UG", 2, globalData.getUGAchievePrice());

		}

		// Scroll to footer & validate Terms & Conditions link
		pp.scrollToFooterGiftOffer();
		softAssertSS(softAssert, pp.clickTermsAndConditionsAndValidate("terms-of-service", "Terms"),
				"Terms & Conditions link navigation is correct", testCaseName, driver);

		softAssert.assertAll();
	}

	// Helper to log and check plan data
	private void logPlansData(PlansandPricing pp, SoftAssert softAssert, String testCaseName, String section) {
		List<String> titles = pp.getPlanTitles();
		softAssertSS(softAssert, !titles.isEmpty(), section + " plan titles: " + titles, testCaseName, driver);

		List<String> prices = pp.getPlanPrices();
		softAssertSS(softAssert, !prices.isEmpty(), section + " plan prices: " + prices, testCaseName, driver);

		List<String> features = pp.getPlanFeatures();
		softAssertSS(softAssert, !features.isEmpty(), section + " plan features: " + features, testCaseName, driver);

		Listeners.extentTest.get().info(section + " Plan Titles: " + titles);
		Listeners.extentTest.get().info(section + " Plan Prices: " + prices);
		Listeners.extentTest.get().info(section + " Plan Features: " + features);
	}

	// Helper to validate all plan modals
	private void validatePlanModals(PlansandPricing pp, SoftAssert softAssert, String testCaseName) {
		for (int i = 0; i < 3; i++) {
			boolean modalOpened = pp.openPlanDetailsModal(i);
			softAssertSS(softAssert, modalOpened, "Modal opened for plan index " + i, testCaseName, driver);

			if (modalOpened) {
				String modalTitle = pp.getModalPlanTitle();
				String offerPrice = pp.getModalOfferPrice();
				List<String> features = pp.getModalFeatureTitles();

				softAssertSS(softAssert, !modalTitle.isEmpty(), "Modal title: " + modalTitle, testCaseName, driver);
				softAssertSS(softAssert, offerPrice != null && !offerPrice.isEmpty(),
						"Modal offer price: " + offerPrice, testCaseName, driver);
				softAssertSS(softAssert, !features.isEmpty(), "Modal features: " + features, testCaseName, driver);

				// Validate Buy Now in modal
				softAssertSS(softAssert, pp.clickFreeSignUpUGAndValidatePortalinModel(portalUrl),
						"Modal Buy Now navigates to Portal", testCaseName, driver);

				pp.closePlanDetailsModal();
			}
		}
	}

	private void validateMobilePlanCard(PlansandPricing pp, SoftAssert softAssert, String testCaseName, String planType,
			int cardIdx, String expectedPrice) throws InterruptedException {

		// Before validation, bring the desired card fully into view!
		switch (cardIdx) {
		case 0:
			pp.goToPlansandPricingPageMobileFree();
			break;
		case 1:
			pp.goToPlansandPricingPageMobileExplore();
			// pp.scrollToPlansandPricingMobileArrow();
			break;
		case 2:
			pp.goToPlansandPricingPageMobileAchieve();
			break;
		}

		// Titles, Prices, Features
		List<String> titles = pp.getPlanTitles();
		softAssertSS(softAssert, !titles.isEmpty(), planType + " " + titles.get(cardIdx) + " plan title found.",
				testCaseName, driver);

		// String actualPrice = pp.getMobilePlanPrice(cardIdx);

		List<String> prices = pp.getPlanPrices();
		String actualPrice = prices.size() > cardIdx ? prices.get(cardIdx) : "";

		// Normalize both strings: trim, collapse spaces, remove non-breaking spaces
		String normalizedActual = actualPrice.trim().replace("\u00A0", " ").replaceAll("\\s+", " ");
		String normalizedExpected = expectedPrice.trim().replace("\u00A0", " ").replaceAll("\\s+", " ");

		softAssertSS(
				softAssert, normalizedActual.equals(normalizedExpected), planType + " " + titles.get(cardIdx)
						+ " price match. Expected: " + normalizedExpected + " | Actual: " + normalizedActual,
				testCaseName, driver);

		List<String> features = pp.getPlanFeatures();
		softAssertSS(softAssert, !features.isEmpty(), planType + " " + titles.get(cardIdx) + " plan features found.",
				testCaseName, driver);

		// Button validation
		boolean btnResult;
		if (planType.equalsIgnoreCase("UG")) {
			if (cardIdx == 0)
				btnResult = pp.clickFreeSignUpUGAndValidatePortal(portalUrl);
			else if (cardIdx == 1)
				btnResult = pp.clickExploreBuyNowUGAndValidatePortal(portalUrl);
			else
				btnResult = pp.clickAchieveBuyNowUGAndValidatePortal(portalUrl);
			softAssertSS(softAssert, btnResult, "UG " + titles.get(cardIdx) + " btn navigates to portal.", testCaseName,
					driver);
		} else {
			if (cardIdx == 0)
				btnResult = pp.clickFreeSignUpPGAndValidatePortal(portalUrl);
			else if (cardIdx == 1)
				btnResult = pp.clickExploreBuyNowPGAndValidatePortal(portalUrl);
			else
				btnResult = pp.clickAchieveBuyNowPGAndValidatePortal(portalUrl);
			softAssertSS(softAssert, btnResult, "PG " + titles.get(cardIdx) + " btn navigates to portal.", testCaseName,
					driver);
		}

		// Modal details
		boolean modalOpened = pp.openPlanDetailsModal(cardIdx);
		softAssertSS(softAssert, modalOpened, planType + " modal opened for " + titles.get(cardIdx), testCaseName,
				driver);
		if (modalOpened) {
			String modalTitle = pp.getModalPlanTitle();
			String offerPrice = pp.getModalOfferPrice();
			List<String> modalFeatures = pp.getModalFeatureTitles();

			softAssertSS(softAssert, !modalTitle.isEmpty(), planType + " modal title: " + modalTitle, testCaseName,
					driver);
			softAssertSS(softAssert, offerPrice != null && !offerPrice.isEmpty(),
					planType + " modal offer price: " + offerPrice, testCaseName, driver);
			softAssertSS(softAssert, !modalFeatures.isEmpty(), planType + " modal features: " + modalFeatures,
					testCaseName, driver);

			softAssertSS(softAssert, pp.clickFreeSignUpUGAndValidatePortalinModel(portalUrl),
					planType + " Modal Buy Now navigates to Portal", testCaseName, driver);

			pp.closePlanDetailsModal();
		}

		// UG coupon validation (only for UG plans)
		if (planType.equalsIgnoreCase("UG") && (cardIdx == 1)) {
			String couponCode = pp.getPlanCouponCode();
			softAssertSS(softAssert, couponCode != null && !couponCode.isEmpty(),
					"UG " + titles.get(cardIdx) + " plan coupon code: " + couponCode, testCaseName, driver);

			List<String> couponPrices = pp.getCouponPrices();
			softAssertSS(softAssert, couponPrices != null && !couponPrices.isEmpty(),
					"UG " + titles.get(cardIdx) + " coupon prices: " + couponPrices, testCaseName, driver);

			softAssertSS(softAssert, pp.clickToCopyPopupCouponCode(),
					"UG " + titles.get(cardIdx) + " coupon copied successfully", testCaseName, driver);

			softAssertSS(softAssert, pp.isElementVisible(pp.copiedToast),
					"UG " + titles.get(cardIdx) + " Copied toast visible.", testCaseName, driver);
		}
	}

}
