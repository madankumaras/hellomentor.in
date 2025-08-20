package Prelogin.Tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import Pre_login.Pageobjects.OneToOneSessionBookingModal;
import Pre_login.testComponents.Listeners;
import Pre_login.testComponents.baseTest;
import resources.ExcelDataProvider;

import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;

public class OneToOneBookingTest extends baseTest {

	// Path and sheet for Excel
	private static final String excelPath = System.getProperty("user.dir")
			+ "/src/test/java/resources/OneToOneBookingData.xlsx";
	private static final String sheetName = "OneToOneBookingData";

	// --------------
	// Existing User Booking Test
	// --------------
	@Test(dataProvider = "ExistingUserBookingData", priority = 1, groups = { "regression" })
	public void testExistingUserBooking(String name, String mobile, String email, String state, String visitType,
			String expectedMentor, String scheduledDate, String slot, String planType) throws InterruptedException {

		SoftAssert softAssert = new SoftAssert();
		OneToOneSessionBookingModal modal = new OneToOneSessionBookingModal(driver);
		String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

		// ------- 2. Logo verification -------
		boolean isLogoDisplayed = modal.isLogoDisplayed();
		hardAssertWithReport(isLogoDisplayed, "Site logo should be displayed on the OnetoOneGuidance page.");

		boolean isFlashPopupPresent = modal.waitForFlashPopupToAppear(20);
		softAssertSS(softAssert, isFlashPopupPresent, "Flash popup should appear after about 15 sec on OnetoOneGuidance page.",
				methodName, driver);

		if (isFlashPopupPresent) {
//			softAssertSS(softAssert, homePage.clickToCopyPopupCouponCode(),
//					"Should be able to click the coupon code in the popup.", methodName, driver);
//			softAssertSS(softAssert, homePage.isElementVisible(homePage.copiedToast),
//					"Copied toast should be visible after clicking coupon code.", methodName, driver);
			modal.closeFlashPopup();
			Listeners.extentTest.get().pass("PASS: Flash popup should be closed after copying coupon code.");
		} else {
			Listeners.extentTest.get()
					.info("INFO: Flash popup was NOT present, so coupon code checks and popup closure were skipped.");
		}

		System.out.println("Excel Slot Param: [" + slot + "]");

		modal.bookSessionButton();

		// Plan type toggle check
		if (planType.equalsIgnoreCase("UG")) {
			modal.selectUG();
		} else {
			softAssertSS(softAssert, modal.isPGActive(), "PG should be active by default", "testExistingUserBooking",
					driver);
		}

		// Fill form
		modal.enterName(name);
		modal.enterMobile(mobile);
		modal.enterEmail(email);
		modal.selectState(state);

		if (visitType.equalsIgnoreCase("Office Visit"))
			modal.selectOfficeVisitSession();
		else if (visitType.equalsIgnoreCase("On Call"))
			modal.selectOnCallSession();
		else
			modal.selectVideoCallSession();

		modal.clickNext();

		// ✅ Check if confirmation page opened
		if (!modal.isBookingConfirmationVisible()) {
			// Log error from first page modal
			String pageError = modal.ModelerrorMsg();
			softAssertSS(softAssert, false, "Booking confirmation page did not open. Error: " + pageError,
					"testExistingUserBooking", driver);
			softAssert.assertAll();
			return; // Stop test here
		}

		// Mentor assignment check
		String actualMentor = modal.getMentorName();
		softAssertSS(softAssert, actualMentor.equals(expectedMentor),
				"Mentor assignment correct. Expected: " + expectedMentor + " | Actual: " + actualMentor,
				"testExistingUserBooking", driver);

		// Select date from Excel
		modal.selectDateByDayText(scheduledDate);

		// ✅ Check if NO slots message shown
		if (modal.isNoSlotsMessageDisplayed()) {
			String noSlotsMsg = "No slots available for date " + scheduledDate;
			softAssertSS(softAssert, false, noSlotsMsg, "testExistingUserBooking", driver);
			softAssert.assertAll();
			return; // Stop test here
		}

		// Try selecting slot by text
		boolean slotSelected = modal.selectSlotByText(slot);

		// ✅ If slot not found, print error from confirmation modal
		if (!slotSelected) {
			// Slot not found, so just log a custom message
			softAssertSS(softAssert, false,
					"Requested slot '" + slot + "' is NOT available for date " + scheduledDate + ".",
					"testExistingUserBooking", driver);
			softAssert.assertAll();
			return; // Stop test here, nothing more to do
		}

		// Continue to booking if slot was selected
		modal.clickSubmit();
		softAssertSS(softAssert, modal.isBookingSuccessVisible(), "Booking success modal displayed",
				"testExistingUserBooking", driver);

		String heading = modal.getSuccessHeading();
		softAssertSS(softAssert, heading != null && !heading.trim().isEmpty(), "Success modal heading: " + heading,
				"testExistingUserBooking", driver);

		modal.closeSuccessModal();
		softAssert.assertAll();
	}

	// --------------
	// New User Mentor Assignment Test (with round robin)
	// --------------
//	@Test(dataProvider = "NewUserBookingData")
//	public void testNewUserMentorAssignment(String name, String mobile, String email, String state, String visitType,
//			String mentorName, String scheduledDate, String slot, String planType,
//			String expectedMentor // Round robin assigned mentor
//	) throws InterruptedException {
//		SoftAssert softAssert = new SoftAssert();
//
//		OneToOneSessionBookingModal modal = new OneToOneSessionBookingModal(driver);
//
//		modal.bookSessionButton();
//		if (planType.equalsIgnoreCase("UG"))
//			modal.selectUG();
//		else
//			modal.selectPG();
//
//		softAssertSS(softAssert, planType.equalsIgnoreCase("PG") ? modal.isPGActive() : modal.isUGActive(),
//				planType + " is active", "testNewUserMentorAssignment", driver);
//
//		modal.enterName(name);
//		modal.enterMobile(mobile);
//		modal.enterEmail(email);
//		modal.selectState(state);
//
//		if (visitType.equalsIgnoreCase("Office Visit"))
//			modal.selectOfficeVisitSession();
//		else if (visitType.equalsIgnoreCase("On Call"))
//			modal.selectOnCallSession();
//		else
//			modal.selectVideoCallSession();
//
//		modal.clickNext();
//
//		String actualMentor = modal.getMentorName();
//
//		softAssertSS(softAssert, actualMentor.equals(expectedMentor),
//				"Mentor assignment correct. Expected: " + expectedMentor + " | Actual: " + actualMentor,
//				"testNewUserMentorAssignment", driver);
//
//		modal.selectDateByDayText(scheduledDate);
//		boolean slotSelected = modal.selectSlotByText(slot);
//		softAssertSS(softAssert, slotSelected, "Slot selected: " + slot, "testNewUserMentorAssignment", driver);
//
//		modal.clickSubmit();
//		softAssertSS(softAssert, modal.isBookingSuccessVisible(), "Booking success modal displayed",
//				"testNewUserMentorAssignment", driver);
//		String heading = modal.getSuccessHeading();
//		softAssertSS(softAssert, heading != null && !heading.trim().isEmpty(), "Success modal heading: " + heading,
//				"testNewUserMentorAssignment", driver);
//
//		modal.closeSuccessModal();
//		softAssert.assertAll();
//	}

	// --------------
	// Data Providers (Excel split)
	// --------------

	@DataProvider(name = "ExistingUserBookingData")
	public Object[][] getExistingUserBookingData() throws Exception {
		// Only include rows where expectedMentor is not blank
		Object[][] allData = ExcelDataProvider.readExcelData(excelPath, sheetName);
		return filterExistingUsers(allData);
	}

//	@DataProvider(name = "NewUserBookingData")
//	public Object[][] getNewUserBookingData() throws Exception {
//		Object[][] allData = ExcelDataProvider.readExcelData(excelPath, sheetName);
//		return filterNewUsersAndAssignExpectedMentor(allData);
//	}

	// Util: Filter rows with mentorName present
	private Object[][] filterExistingUsers(Object[][] allData) {
		return java.util.Arrays.stream(allData).filter(row -> row[5] != null && !row[5].toString().trim().isEmpty()) // mentorName
																														// at
																														// [5]
				.map(row -> new Object[] { row[0], row[1], row[2], row[3], row[4], row[5], row[6], row[7], row[8] }) // expected
				// order
				// for
				// test
				.toArray(Object[][]::new);
	}

	// Util: For new users, calculate expected mentor using round robin, return
	// correct columns for test
//	private Object[][] filterNewUsersAndAssignExpectedMentor(Object[][] allData) {
//		String[] ugMentors = { "Rachana R", "Manasa N", "Rajosree Chakraborty", "Sanjana S", "Prajwal Chandra", "Gayathri G" };
//		String[] pgMentors = { "Mentor PG 1", "Mentor PG 2", "Mentor PG 3", "Mentor PG 4", "Mentor PG 5" };
//
//		java.util.List<Object[]> filtered = new java.util.ArrayList<>();
//		int ugCount = 0;
//		int pgCount = 0;
//
//		for (Object[] row : allData) {
//			String mentorName = row[5] != null ? row[5].toString().trim() : "";
//			String planType = row[8] != null ? row[8].toString().trim().toUpperCase() : "";
//
//			if (mentorName.isEmpty()) {
//				String expectedMentor;
//				if (planType.equals("UG")) {
//					expectedMentor = ugMentors[ugCount % ugMentors.length];
//					ugCount++;
//				} else {
//					expectedMentor = pgMentors[pgCount % pgMentors.length];
//					pgCount++;
//				}
//				// Map columns in the same order as test method!
//				filtered.add(new Object[] { row[0], // name
//						row[1], // mobile
//						row[2], // email
//						row[3], // state
//						row[4], // visitType
//						row[5],
//						row[6], // date
//						row[7], // slot
//						row[8],
//						expectedMentor // calculated mentor
//				});
//			}
//		}
//		return filtered.toArray(new Object[0][0]);
//
	@Test(priority = 2, groups = { "negative", "regression" })
	public void testBookingModalNegativeValidation() throws InterruptedException {
		SoftAssert softAssert = new SoftAssert();
		OneToOneSessionBookingModal modal = new OneToOneSessionBookingModal(driver);

		// 1. Open modal
		modal.bookSessionButton();

		// 2. Verify PG is active
		ExtentTest testReport = Listeners.extentTest.get();
		if (modal.isPGActive()) {
			testReport.pass("PG should be active by default");
		} else {
			Assert.fail("PG toggle was NOT active by default");
			Assert.fail("PG toggle not active");
		}

		// 3. Click Next with no data (triggers validation errors)
		modal.clickNext();

		// 4. Capture all modal error messages
		List<String> actualErrorMessages = modal.getModalAllErrorMessages();
		// System.out.println("Actual Error Messages: " + actualErrorMessages);

		// 5. Define expected errors (update the text below to match app exactly!)
		List<String> expectedErrorMessages = List.of("Name cannot be empty", "Phone number cannot be empty",
				"Email cannot be empty", "Please select any state");

		// 6. Validate each expected error
		for (String expected : expectedErrorMessages) {
			boolean found = actualErrorMessages.stream()
					.anyMatch(msg -> msg.replace("*", "").trim().equalsIgnoreCase(expected.trim())); 
			if (found) {
				testReport.pass("PASS: Found expected error message: \"" + expected + "\"");
			} else {
				Assert.fail("FAIL: Expected error message missing: \"" + expected + "\"");
				Assert.fail("Missing error: " + expected);
			}
		}

		// 7. Close modal
		modal.closeSuccessModal();

		// 8. Assert at the end
		softAssert.assertAll();
	}

}
