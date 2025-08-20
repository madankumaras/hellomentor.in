package Pre_login.Pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Pre_login_base.AbstractComponents.basePage;

public class OneToOneSessionBookingModal extends basePage {

	// --- Main Modal Elements ---

	@FindBy(xpath = "//button[@id='home-landingsection-booksession']")
	private WebElement homePagebookSessionButton;

	@FindBy(css = ".bookmodal_modal_main_container__KGuGb")
	private WebElement modalContainer;

	@FindBy(css = ".bookmodal_modal_heading_fnt__13fzy")
	private WebElement modalHeading;

	@FindBy(css = ".bookmodal_modal_heading_fnt_para__LTsP2")
	private WebElement modalSubHeading;

	/** UG/PG Toggles */
	@FindBy(css = ".NewCustomCourse_font_ug__oMoEf")
	private WebElement ugToggle;

	@FindBy(css = ".NewCustomCourse_active_font_ug___JK_r")
	private WebElement ugState;

	@FindBy(css = ".NewCustomCourse_font_pg__uL5kL")
	private WebElement pgToggle;

	@FindBy(css = ".NewCustomCourse_active_font_pg__GTd5b")
	private WebElement pgState;

	/** Form Inputs */
	@FindBy(css = "input[name='firstName']")
	private WebElement nameInput;
	@FindBy(css = ".react-tel-input input[type='tel']")
	private WebElement mobileInput;
	@FindBy(css = "input[name='email']")
	private WebElement emailInput;

	/** State selector */
	@FindBy(xpath = "//input[@placeholder='Select State']")
	private WebElement stateInput;
	
	@FindBy(css = ".bookmodal_couponregister_error__djTiB")
	private WebElement modelError;

	@FindBy(css = ".bookmodal_couponregister_error__djTiB")
	private List<WebElement> modeAllErrormsg;

	@FindBy(css = ".bookmodal_state_list__loCik li p")
	private List<WebElement> stateDropdownOptions;

	/** Session Type radio buttons & labels */
	@FindBy(css = "input[id='Office Visit']")
	private WebElement officeVisitRadio;

	@FindBy(css = "input[id='On Call']")
	private WebElement onCallRadio;

	@FindBy(css = "input[id='Video Call']")
	private WebElement videoCallRadio;

	@FindBy(css = ".bookmodal_error_msg__0iiBy")
	private WebElement modelErrormsg;

	// "Next" button
	@FindBy(css = ".bookmodal_sessions_btn_modal__UgPv6")
	private WebElement nextButton;

	// --- Booking Confirmation Modal ---
	@FindBy(css = ".modal_main_container_")
	private WebElement bookingConfirmationContainer;

	@FindBy(css = ".modal_heading_title_fn")
	private WebElement bookingConfirmationHeading;

	@FindBy(css = ".modal_heading_fnt")
	private WebElement mentorName;

	@FindBy(css = ".react-calendar__tile:not([disabled])")
	private List<WebElement> activeDays;

	// List of ALL available time slot elements (each time as a <p> inside
	// .modal_time_fnt)
	@FindBy(css = ".modal_time_slots_container .modal_time_fnt")
	private List<WebElement> availableSlots;

	// one slot to wait
	@FindBy(css = ".modal_time_slots_container")
	public WebElement oneslot;

	@FindBy(css = ".modal_para_no_slots")
	private WebElement noSlotsMessage;

	@FindBy(css = ".calender_select_error_validate")
	private WebElement SelectslotErrormsg;

	// "Submit" button in confirmation booking screen
	@FindBy(css = ".btn_submit")
	private WebElement submitButton;

	// --- Success Modal ---
	@FindBy(css = ".booksuccessfull_modal_main_container__PMY2i")
	private WebElement bookingSuccessContainer;

	@FindBy(css = ".booksuccessfull_modal_heading_fnt__K0E_J")
	private WebElement bookingSuccessHeading;

	@FindBy(css = ".bookmodal_btn_close___Dmz_c")
	private WebElement bookingSuccessCloseBtn;

	public OneToOneSessionBookingModal(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// ========== ACTIONS ==========

	public void bookSessionButton() {
		homePagebookSessionButton.click();
	}

	/** Select UG or PG */
	public void selectUG() {
		ugToggle.click();
	}

	public boolean isUGActive() {
		scrollToElement(ugState);
		return ugState.getAttribute("class").contains("pg_active");
	}

	public void selectPG() {
		pgToggle.click();
	}

	public boolean isPGActive() {
		scrollToElement(pgState);
		return pgState.getAttribute("class").contains("active");
	}

	/** Fill booking form */
	public void enterName(String name) {
		nameInput.clear();
		nameInput.sendKeys(name);
	}

	public void enterMobile(String mobile) {
		mobileInput.click();
		mobileInput.clear();
		mobileInput.sendKeys(mobile);
	}

	public void enterEmail(String email) {
		emailInput.clear();
		emailInput.sendKeys(email);
	}

	/** Select state (by visible text) */
	public void selectState(String stateName) {
		stateInput.click();
		// Wait for dropdown, then pick matching state
		for (WebElement el : stateDropdownOptions) {
			if (el.getText().equalsIgnoreCase(stateName)) {
				el.click();
				break;
			}
		}
	}

	/** Set session type */
	public void selectOfficeVisitSession() {
		officeVisitRadio.click();
	}

	public void selectOnCallSession() {
		onCallRadio.click();
	}

	public void selectVideoCallSession() {
		videoCallRadio.click();
	}

	public String ModelerrorMsg() {
		return modelErrormsg.getText();
	}

	public List<String> getModalAllErrorMessages() {

		waitForWebElementToAppear(modelError, 8);
		// Return trimmed text of each error
		return modeAllErrormsg.stream().map(e -> e.getText().trim()).collect(Collectors.toList());
	}

	/** Click Next to proceed to booking confirmation */
	public void clickNext() {
		nextButton.click();
	}

	/** --- Booking Confirmation Modal --- */
	public boolean isBookingConfirmationVisible() {
		return bookingConfirmationContainer.isDisplayed();
	}

	public String getBookingConfirmationHeading() {
		return bookingConfirmationHeading.getText();
	}

	/** --- Booking Confirmation Page --- */
	public String getMentorName() {
		return mentorName.getText();
	}

	/** Get all available dates */
	public void selectFirstAvailableDate() {
		waitForWebElementToAppear(activeDays.get(0), 8).click();
	}

	// ** Selects available date

	public void selectDateByDayText(String day) {
		for (WebElement dateBtn : activeDays) {
			if (dateBtn.getText().trim().equals(day.trim())) {
				dateBtn.click();
				// waitForWebElementToAppear(oneslot, 10);
				break;
			}
		}
	}

	/**
	 * Get all available slot times as List<String>
	 */
	public List<String> getAllAvailableSlotTexts() {
		return availableSlots.stream().map(WebElement::getText).toList();
	}

	/**
	 * Select the N-th available slot (0-based)
	 */
	public void selectSlotByIndex(int idx) {
		availableSlots.get(idx).click();
	}

	/**
	 * Select a slot by visible text (e.g., "10:00 am") Returns true if found and
	 * clicked, false otherwise.
	 */
	public boolean selectSlotByText(String slotText) {
		System.out.println("Trying to select slot: [" + slotText + "]");
		for (WebElement slot : availableSlots) {
			String slotValue = slot.getText().replace("\u00A0", " ").replaceAll("\\s+", " ").trim();
			System.out.println("Available slot: [" + slotValue + "]");
			if (slotValue.equalsIgnoreCase(slotText.trim())) {
				slot.click();
				return true;
			}
		}
		return false;
	}

	/** Check if no slots are available */
	public boolean isNoSlotsMessageDisplayed() {
		try {
			return noSlotsMessage.isDisplayed()
					&& noSlotsMessage.getText().trim().equalsIgnoreCase("Slots are not available");
		} catch (Exception e) {
			return false;
		}
	}

	public String selectSloterrorMsg() {
		return SelectslotErrormsg.getText();
	}

	public boolean areSlotsAvailable() {
		return !availableSlots.isEmpty(); // Your slot list locator as per previous message
	}

	/** Click submit for booking confirmation */
	public void clickSubmit() {
		submitButton.click();
	}

	/** --- Booking Success Modal --- */
	public boolean isBookingSuccessVisible() {
		return bookingSuccessHeading.isDisplayed();
	}

	public String getSuccessHeading() {
		return bookingSuccessHeading.getText();
	}

	/** Close the booking success modal */
	public void closeSuccessModal() {
		bookingSuccessCloseBtn.click();
	}
}
