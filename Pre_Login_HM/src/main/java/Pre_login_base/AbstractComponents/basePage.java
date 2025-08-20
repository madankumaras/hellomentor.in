package Pre_login_base.AbstractComponents;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public abstract class basePage {
	protected WebDriver driver;
	protected WebDriverWait wait;

	// --- Mobile Components -----

	// 'More' or Hamburger Menu icon ---
	@FindBy(css = ".header_mobile_menu__tgRYy")
	protected WebElement mobileMenuIcon;

	@FindBy(xpath = "//p[normalize-space()='Events']")
	private WebElement mobileEventsLink;

	@FindBy(xpath = "//p[@class='routesComponentMobile_font_sub_styles__faGJp'][normalize-space()='More']")
	private WebElement mobileMoreLink;
	
	@FindBy(xpath = "//em[@id='zs-tip-close']")
	private WebElement supportclosebtn;

	// --- Header/Logo (Web/mob) ---
	@FindBy(css = ".header_navbar_brand__syD_Y img[alt='logo']")
	private WebElement siteLogo;

	@FindBy(css = ".routesComponent_navbar_active_navlink__AQOZi")
	private WebElement moreDropdown;

	// ---one-to-one session Book Now button (Web/mob) ---

	@FindBy(xpath = "//button[normalize-space()='Book Now']")
	public WebElement BookNowButton;

	// Modal container for Book Your Free Session
	@FindBy(css = ".bookmodal_modal_main_container__KGuGb")
	protected WebElement bookSessionModal;

	// Modal heading to help verify popup
	@FindBy(css = ".bookmodal_modal_heading_fnt__13fzy")
	protected WebElement bookSessionModalHeading;

	// Close icon/button for the modal
	@FindBy(xpath = "//*[name()='path' and contains(@fill-rule,'evenodd')]")
	private WebElement bookSessionModalCloseBtn;

	// Flash Popup ElementsS

	@FindBy(css = ".flashPopup_flash_popup_modal_container__dsnvr")
	private WebElement flashPopupModal;

	@FindBy(css = ".flashPopup_learn_more_btn__tpPGA")
	private WebElement flashPopupLearnMoreBtn;

	@FindBy(css = ".flashPopup_close_btn__CgVV7")
	private WebElement flashPopupCloseBtn;

	@FindBy(css = ".flashPopup_coupon_code__RmZsP > p")
	private WebElement popupCouponCode;

	@FindBy(css = ".copiedToast_copied_container_active__V0X7g")
	public WebElement copiedToast;

	// Constructor
	public basePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Wait for a WebElement directly (returns the same WebElement after visible)
	public WebElement waitForWebElementToAppear(WebElement element, int seconds) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

//	// Wait for element using By (returns the WebElement)
//	public WebElement waitForElementAtIndex(List<WebElement> elements, int index) {
//	    if (elements == null || elements.isEmpty()) {
//	        throw new NoSuchElementException("Element list is empty or null");
//	    }
//	    if (index < 0 || index >= elements.size()) {
//	        throw new IndexOutOfBoundsException("Invalid index: " + index);
//	    }
//	    return wait.until(ExpectedConditions.visibilityOf(elements.get(index)));
//	}



	// Common method: Click element
	protected void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	// Type text into input field
	protected void enterText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

	// Read text from an element
	protected String getText(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).getText();
	}

	// Is element displayed
	public boolean isElementVisible(WebElement element) {
		try {
			return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Get attribute value
	public String getAttribute(WebElement element, String attribute) {
		waitForWebElementToAppear(element, 8);
		return element.getAttribute(attribute);
	}

	// Scroll to an element (centered to avoid header overlap)
	public void scrollToElement(WebElement element) {
		waitForWebElementToAppear(element, 8);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

		try {
			Thread.sleep(1000); // Optional: Allow time for scroll animation
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	// Scroll to an elements (centered to avoid header overlap)
	public void scrollToElements(List<WebElement> elements) {
	    if (!elements.isEmpty()) {
	        WebElement firstElement = elements.get(0);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", firstElement);
	        try {
	            Thread.sleep(1000);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}


	// From mobile, open hamburger and click 'Contact Us'
	public void openmobileMenuIcon() {
		mobileMenuIcon.click();

	}

	// Click the mobile 'Events' link
	public void openMobileEvents() {
		mobileMenuIcon.click();
		scrollToElement(mobileEventsLink);
		mobileEventsLink.click();
	}

	// Click the mobile 'More' link
	public void openMobileMore() {
		mobileMenuIcon.click();
		scrollToElement(mobileMoreLink);
		mobileMoreLink.click();
	}

	public void supporticon() {
		scrollToElement(supportclosebtn);
		waitForWebElementToAppear(supportclosebtn, 8);
		supportclosebtn.click();
	}
	
	// Check if the site logo is displayed
	public boolean isLogoDisplayed() {
		return siteLogo.isDisplayed();
	}

	// more dropdown
	public void clickMoreDropdown() {
		moreDropdown.click();
	}

	// Click Book Now and wait for modal to appear
	public boolean openBookNowModalAndClose(WebElement btn, int maxWaitSeconds) {
		try {
			// Click Book Now button
			// System.out.println(btn);
			scrollToElement(btn); // Ensure it's in view
			waitForWebElementToAppear(btn, 8); // Wait for it to be visible
			click(btn);

			// Wait for modal
			waitForWebElementToAppear(bookSessionModal, 8); // Uses your built-in wait

			// Verify heading visibility
			if (isElementVisible(bookSessionModalHeading)) {
				// Try to close with the close button
				if (isElementVisible(bookSessionModalCloseBtn)) {
					click(bookSessionModalCloseBtn);
				} else {
					// Fallback: send ESC key
					bookSessionModal.sendKeys(Keys.ESCAPE);
				}
				return true; // Modal loaded and closed successfully
			}
			return false; // Heading not visible means modal didn't load properly
		} catch (Exception e) {
			return false; // Any failure results in false
		}
	}

	// Wait for the flash popup to be visible (e.g., after 15 sec of page load)
	public boolean waitForFlashPopupToAppear(int maxWaitSecs) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(maxWaitSecs))
					.until(ExpectedConditions.visibilityOf(flashPopupModal));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	// Click "Learn More" button, verify navigation (same tab), and return to
	// previous page
	public boolean clickLearnMore(String expectedUrlSubstring, String expectedTitleKeyword) {
		try {
			waitForWebElementToAppear(flashPopupLearnMoreBtn, 10).click();

			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.urlContains(expectedUrlSubstring));

			String actualUrl = driver.getCurrentUrl();
			String actualTitle = driver.getTitle();

			boolean urlOk = actualUrl.toLowerCase().contains(expectedUrlSubstring.toLowerCase());
			boolean titleOk = actualTitle.toLowerCase().contains(expectedTitleKeyword.toLowerCase());
			boolean notError = !actualTitle.toLowerCase().contains("error") && !actualTitle.contains("404");

			// Go back to previous page to resume the test flow
			driver.navigate().back();

			return urlOk && titleOk && notError;
		} catch (Exception e) {
			return false;
		}
	}

	// Click the close ("x") button on the popup, if it exists
	public void closeFlashPopup() {
		try {
			if (flashPopupCloseBtn.isDisplayed()) {
				flashPopupCloseBtn.click();
			}
		} catch (Exception e) {
			// Ignore if popup not present
		}
	}

	// Read the Coupon code displayed in the popup ("HM5000"), returns code text or
	// null
	public String getFlashPopupCouponCode() {
		try {
			return waitForWebElementToAppear(popupCouponCode, 8).getText();
		} catch (Exception e) {
			return null;
		}
	}

	public boolean clickToCopyPopupCouponCode() {
		try {
			waitForWebElementToAppear(popupCouponCode, 8).click();
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}
