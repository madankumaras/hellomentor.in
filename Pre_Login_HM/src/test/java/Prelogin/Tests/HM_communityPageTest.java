package Prelogin.Tests;

import org.testng.annotations.Test;
import Pre_login.Pageobjects.HM_community;
import Pre_login.Pageobjects.HM_community.JoinLinkValidationResult;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import org.testng.asserts.SoftAssert;
import java.util.List;

public class HM_communityPageTest extends baseTest {

	@Test(groups = { "regression" })
	public void hmCommunityPageWorkflowTest() throws InterruptedException {
		HM_community communityPage = new HM_community(driver);
		SoftAssert softAssert = new SoftAssert();
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
		String platform = globalData.getPlatform();

		// Step 1: Navigate to Community Page
		if (platform.equalsIgnoreCase("web")) {
			driver.get(globalData.getBaseUrl());
			communityPage.goToCommunityPage();
			Listeners.extentTest.get().pass("PASS: Navigated to HM Community page [Web].");
		} else {
			communityPage.goToCommunityPageMobile();
			Listeners.extentTest.get().pass("PASS: Navigated to HM Community page [Mobile].");
		}

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = communityPage.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the HM_community page.");

		boolean isFlashPopupPresent = communityPage.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent,
				"Flash popup should appear after about 15 sec on HM-community Page.", methodName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, communityPage.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", methodName, driver);
//			softAssertSS(softAssert, communityPage.isElementVisible(aboutUsPage.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", methodName, driver);
			communityPage.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		// Step 2: Validate clicking Join Now & scrolling to community section
		boolean joined = communityPage.clickFirstJoinNowAndScrollToCommunitySection();
		softAssertSS(softAssert, joined, "Clicking First Join Now and scrolling to community section should succeed.",
				methodName, driver);

		// Step 3: Verify UG card titles are not empty
		List<String> ugCardTitles = communityPage.getVisibleStateNames();
		softAssertSS(softAssert, !ugCardTitles.isEmpty(), "UG Community card titles should not be empty.", methodName,
				driver);
		Listeners.extentTest.get().info("UG Community card titles: " + ugCardTitles);

		// Step 4: UG tab - WhatsApp join links validation per state
		communityPage.selectUG();
		List<JoinLinkValidationResult> waUgResults = communityPage.getJoinLinkValidationResults(true, driver);
		for (JoinLinkValidationResult res : waUgResults) {
			boolean pass = res.exception == null && res.actualStateName != null
					&& res.actualStateName.trim().toLowerCase().contains(res.expectedState.trim().toLowerCase());
			String actualSafe = res.actualStateName == null ? "<null>" : res.actualStateName;
			String logMsg = String.format("WhatsApp: Expected='%s', Actual='%s'%s", res.expectedState, actualSafe,
					res.exception != null ? " EXCEPTION: " + res.exception.getMessage() : "");
			softAssertSS(softAssert, pass, logMsg, methodName + "_WA_UG_" + res.expectedState.replaceAll("\\s+", "_"),
					driver);
		}

		// Step 5: UG tab - Telegram join links validation per state
		List<JoinLinkValidationResult> tgUgResults = communityPage.getJoinLinkValidationResults(false, driver);
		for (JoinLinkValidationResult res : tgUgResults) {
			boolean pass = res.exception == null && res.actualStateName != null
					&& res.actualStateName.trim().toLowerCase().contains(res.expectedState.trim().toLowerCase());
			String actualSafe = res.actualStateName == null ? "<null>" : res.actualStateName;
			String logMsg = String.format("Telegram: Expected='%s', Actual='%s'%s", res.expectedState, actualSafe,
					res.exception != null ? " EXCEPTION: " + res.exception.getMessage() : "");
			softAssertSS(softAssert, pass, logMsg, methodName + "_TG_UG_" + res.expectedState.replaceAll("\\s+", "_"),
					driver);
		}

		// Step 6: Verify PG card titles are not empty
		communityPage.selectPG();
		List<String> pgCardTitles = communityPage.getVisibleStateNames();
		softAssertSS(softAssert, !pgCardTitles.isEmpty(), "PG Community card titles should not be empty.", methodName,
				driver);
		Listeners.extentTest.get().info("PG Community card titles: " + pgCardTitles);

		// Step 7: PG tab - WhatsApp join links validation per state
		communityPage.selectPG(); // Ensure PG tab is active
		List<JoinLinkValidationResult> waPgResults = communityPage.getJoinLinkValidationResults(true, driver);
		for (JoinLinkValidationResult res : waPgResults) {
			boolean pass = res.exception == null && res.actualStateName != null
					&& res.actualStateName.trim().toLowerCase().contains(res.expectedState.trim().toLowerCase());
			String actualSafe = res.actualStateName == null ? "<null>" : res.actualStateName;
			String logMsg = String.format("WhatsApp: Expected='%s', Actual='%s'%s", res.expectedState, actualSafe,
					res.exception != null ? " EXCEPTION: " + res.exception.getMessage() : "");
			softAssertSS(softAssert, pass, logMsg, methodName + "_WA_PG_" + res.expectedState.replaceAll("\\s+", "_"),
					driver);
		}

		// Step 8: PG tab - Telegram join links validation per state
		List<JoinLinkValidationResult> tgPgResults = communityPage.getJoinLinkValidationResults(false, driver);
		for (JoinLinkValidationResult res : tgPgResults) {
			boolean pass = res.exception == null && res.actualStateName != null
					&& res.actualStateName.trim().toLowerCase().contains(res.expectedState.trim().toLowerCase());
			String actualSafe = res.actualStateName == null ? "<null>" : res.actualStateName;
			String logMsg = String.format("Telegram: Expected='%s', Actual='%s'%s", res.expectedState, actualSafe,
					res.exception != null ? " EXCEPTION: " + res.exception.getMessage() : "");
			softAssertSS(softAssert, pass, logMsg, methodName + "_TG_PG_" + res.expectedState.replaceAll("\\s+", "_"),
					driver);
		}

		// Step 9: Search validation

		String searchTerm = "Karna";
		communityPage.searchByStateName(searchTerm);
		List<String> searchedStates = communityPage.getVisibleStateNames();
		boolean match = searchedStates.stream().anyMatch(s -> s.toLowerCase().contains(searchTerm.toLowerCase()));
		softAssertSS(softAssert, match, "Search results should contain: " + searchTerm, methodName + "_Search", driver);
		Listeners.extentTest.get().info("Search results for '" + searchTerm + "': " + searchedStates);

		// Step 10: Telegram and WhatsApp icon visibility (mobile only)
		if (platform.equalsIgnoreCase("mobile")) {
			boolean tgIcon = communityPage.isTelegramIconVisible();
			boolean waIcon = communityPage.isWhatsAppIconVisible();
			softAssertSS(softAssert, tgIcon, "Telegram icon should be visible.", methodName + "_TelegramIcon", driver);
			softAssertSS(softAssert, waIcon, "WhatsApp icon should be visible.", methodName + "_WhatsAppIcon", driver);
			Listeners.extentTest.get().pass("PASS: Telegram and WhatsApp icons visibility validated.");
		}

		// Assert all soft assertions so failures throw here with messages/screenshots
		softAssert.assertAll();

		// ------- 6. Book Now modal scenario -------
		boolean modalFlowOk = communityPage.openBookNowModalAndClose(communityPage.BookNowButton, 15);
		hardAssertWithReport(modalFlowOk, "Book Now modal should appear and close correctly after clicking Book Now.");
	}
}
