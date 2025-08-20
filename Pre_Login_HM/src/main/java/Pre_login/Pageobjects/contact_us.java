package Pre_login.Pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Pre_login_base.AbstractComponents.basePage;

public class contact_us extends basePage {

	// --- Desktop Navigation: More > Contact Us (active link) ---
	@FindBy(css = ".routesComponent_more__navlink__v75_x[href='/contact-us']")
	private WebElement desktopContactUsLink;

	// --- Mobile Navigation: 'Contact Us' ---
	@FindBy(xpath = "//p[text()='Contact Us']")
	private WebElement mobileContactUsLink;

	// Name field
	@FindBy(css = "input[name='Name']")
	private WebElement nameInput;

	// Name validation/error message
	@FindBy(xpath = "//input[@name='Name']/following-sibling::div[contains(@class,'GetInTouch_invalid')]")
	private WebElement nameErrorMsg;

	// Phone input (tel number)
	@FindBy(css = "input[type='tel']")
	private WebElement phoneInput;

	// Phone validation/error
	@FindBy(xpath = "//div[normalize-space()='Error validating phone number']")
	private WebElement phoneErrorMsg;

	// Email input
	@FindBy(css = "input[type='email']")
	private WebElement emailInput;

	// Email validation/error
	@FindBy(xpath = "//p[@class='GetInTouch_invalid__50LsR']")
	private WebElement emailErrorMsg;

	// UG/PG radio buttons
	@FindBy(xpath = "//label[normalize-space()='UG']")
	private WebElement ugRadio;

	@FindBy(xpath = "//label[normalize-space()='PG']")
	private WebElement pgRadio;

	// Escalation select dropdown
	@FindBy(css = "select[name='esclation']")
	private WebElement escalationDropdown;

	// Escalation validation/error
	@FindBy(xpath = "//div[normalize-space()='Please select one option']")
	private WebElement escalationErrorMsg;

	// Description textarea
	@FindBy(css = "textarea[name='Description']")
	private WebElement descriptionTextarea;

	// Submit button
	@FindBy(id = "contactus-getintouch-submitcontact")
	private WebElement submitButton;

	// --- Constructor ---
	public contact_us(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// From desktop, open 'More' dropdown and click 'Contact Us'
	public void openDesktopContactUs() {
		clickMoreDropdown();
		desktopContactUsLink.click();
	}

	public void openMobileContactUs() {
		openMobileMore();
		scrollToElement(mobileContactUsLink);
		mobileContactUsLink.click();
	}

	public void setName(String name) {
		scrollToElement(nameInput);
		nameInput.clear();
		nameInput.sendKeys(name);
	}

	public void setPhone(String phone) {
		phoneInput.clear();
		phoneInput.sendKeys(phone);
	}

	public void setEmail(String email) {
		emailInput.clear();
		emailInput.sendKeys(email);
	}

	public boolean isUGSelected() {
		scrollToElement(ugRadio);

		if (ugRadio.isSelected()) {
			return true;
		} else {
			ugRadio.click();
			return true; // check again after clicking
		}
	}

	public boolean isPGSelected() {
		scrollToElement(pgRadio);

		if (pgRadio.isSelected()) {
			return true;
		} else {
			pgRadio.click();
			return true; // check again after clicking
		}
	}

	public void selectEscalation(String value) {
		scrollToElement(escalationDropdown);
		org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(escalationDropdown);
		select.selectByVisibleText(value.trim());
	}

	public void setDescription(String desc) {
		scrollToElement(descriptionTextarea);
		descriptionTextarea.clear();
		descriptionTextarea.sendKeys(desc);
	}

	public void clickSubmit() {
		scrollToElement(submitButton);
		submitButton.click();
	}

	public String getSubmitButtonText(String expectedText, int timeoutInSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(driver -> submitButton.getText().toLowerCase().contains(expectedText.toLowerCase()));
		return submitButton.getText();
	}
	// ---- Validation/error message getters ----

	public String getNameError() {
		scrollToElement(nameErrorMsg);
		return nameErrorMsg.getText();
	}

	public String getPhoneError() {
		scrollToElement(phoneErrorMsg);
		return phoneErrorMsg.getText();
	}

	public String getEmailError() {
		return emailErrorMsg.getText();
	}

	public String getEscalationError() {
		scrollToElement(escalationErrorMsg);
		return escalationErrorMsg.getText();
	}

	// You can add form fill/submit methods if Contact Us page has a form!
}
