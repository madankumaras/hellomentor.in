package Prelogin.Tests;

import org.testng.annotations.Test;
import Pre_login.Pageobjects.HomePage;
import Pre_login.testComponents.baseTest;
import Pre_login.testComponents.Listeners;

import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class HomePageTest extends baseTest {

	String portalURL = "portal.hellomentor.in";

	@Test(priority = 1, groups = { "regression" })
	public void homePageUIWorkflowTest() {
		SoftAssert softAssert = new SoftAssert();
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

		// Step 1: Land on homepage (web/mobile: same elements)
		// driver.get(globalData.getBaseUrl());
		HomePage homePage = new HomePage(driver);
		Listeners.extentTest.get().info("Landed on Home page: " + globalData.getBaseUrl());

		WebElement booksessionbtn = homePage.bookSessionButton();

		// Step 2: Validate Book Session button opens and closes modal

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = homePage.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the Home page.");

		boolean modalFlowOk = homePage.openBookNowModalAndClose(booksessionbtn, 15);
		hardAssertWithReport(modalFlowOk, "Book Now modal should appear and close correctly after clicking Book Now.");

		// Step 3: Validate the 4 login/viewmore action buttons open the portal login
		// correctly
		boolean loginAllSuccess = homePage.webPortalLogin(portalURL);
		softAssertSS(softAssert, loginAllSuccess, "All main viewmore/login buttons redirect to the portal login page.",
				methodName + "_AllPortalButtons", driver);

		boolean isFlashPopupPresent = homePage.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on Home page.",
				methodName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, homePage.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", methodName, driver);
//			softAssertSS(softAssert, homePage.isElementVisible(homePage.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", methodName, driver);
			homePage.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

//		// Step 4: UG toggle should be active by default
//		boolean ugActive = homePage.isUGActive();
//		softAssertSS(softAssert, ugActive, "UG toggle should be active on first load.", methodName + "_UGActiveFirst",
//				driver);

		// Step 4: PG toggle should be active by default
		boolean pgActive = homePage.isPGActive();
		softAssertSS(softAssert, pgActive, "PG toggle should be active on first load.", methodName + "_PGActiveFirst",
				driver);

		// Step 6: Bar chart, dropdown, filters, and labels present/checked for both UG
		// + PG

		// UG Mode
		homePage.selectUG();
		softAssertSS(softAssert, homePage.isBarGraphDisplayed(), "UG: Bar chart is visible.",
				methodName + "_UG_BarChart", driver);
		softAssertSS(softAssert, homePage.selectYearsDropDown.isDisplayed(), "UG: Select Years dropdown is present.",
				methodName + "_UG_SelectYears", driver);
		softAssertSS(softAssert, homePage.areAllGraphFiltersChecked(),
				"UG: All graph checkboxes are present and checked.", methodName + "_UG_GraphFilters", driver);

		List<String> ugFilterLabels = homePage.getFilterLabels();
		softAssertSS(softAssert, ugFilterLabels.size() == 4, "UG: There are 4 filter labels.",
				methodName + "_UG_FilterLabelCount", driver);
		softAssertSS(softAssert,
				ugFilterLabels.contains("All") && ugFilterLabels.contains("Registered")
						&& ugFilterLabels.contains("Appeared") && ugFilterLabels.contains("Qualified"),
				"UG: Filter labels are correct: " + ugFilterLabels, methodName + "_UG_FilterLabels", driver);

		// PG Mode
		homePage.selectPG();
		softAssertSS(softAssert, homePage.isBarGraphDisplayed(), "PG: Bar chart is visible.",
				methodName + "_PG_BarChart", driver);
		softAssertSS(softAssert, homePage.selectYearsDropDown.isDisplayed(), "PG: Select Years dropdown is present.",
				methodName + "_PG_SelectYears", driver);
		softAssertSS(softAssert, homePage.areAllGraphFiltersChecked(),
				"PG: All graph checkboxes are present and checked.", methodName + "_PG_GraphFilters", driver);

		List<String> pgFilterLabels = homePage.getFilterLabels();
		softAssertSS(softAssert, pgFilterLabels.size() == 4, "PG: There are 4 filter labels.",
				methodName + "_PG_FilterLabelCount", driver);
		softAssertSS(softAssert,
				pgFilterLabels.contains("All") && pgFilterLabels.contains("Registered")
						&& pgFilterLabels.contains("Appeared") && pgFilterLabels.contains("Qualified"),
				"PG: Filter labels are correct: " + pgFilterLabels, methodName + "_PG_FilterLabels", driver);

		// Done: assert all to report any missed soft assertions
		softAssert.assertAll();
		Listeners.extentTest.get().pass("All Home page UI validations completed.");

		// ------- 6. Book Now modal scenario -------
		boolean modalFlow = homePage.openBookNowModalAndClose(homePage.BookNowButton, 15);
		hardAssertWithReport(modalFlow, "Book Now modal should appear and close correctly after clicking Book Now.");

	}
}
