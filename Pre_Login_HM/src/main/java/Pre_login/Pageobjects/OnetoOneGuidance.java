package Pre_login.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;

import java.util.List;
import java.util.Set;

import Pre_login_base.AbstractComponents.basePage;

public class OnetoOneGuidance extends basePage {

	@FindBy(xpath = "//a[normalize-space()='One to One NEET Guidance']")
	private WebElement oneToOneNeetGuidanceLink;

	@FindBy(xpath = "//button[@id='onetoone-herosection-booksession']")
	private WebElement bookNowButton;

	@FindBy(id = "onetoone-advancedtool-login")
	private WebElement PortalloginButton;

	// --- Section wrapper (main container) ---
	@FindBy(css = ".Section9_mainContainer__MQujJ")
	private WebElement sectionMain;

	// All tool/resource cards
	@FindBy(css = ".Section9_cardContainer__JWScZ .Card_cardContainer__4Fu3I")
	private List<WebElement> cards;

	// The "Get Started - It's FREE" button
	@FindBy(xpath = "//a[@href='https://portal.hellomentor.in/login']")
	private WebElement getStartedBtnLink;

	// --- 1-to-1 Session Banner Section Elements ---

	// Main webinar banner container
	@FindBy(css = ".oneToOneBanner_webinar_banner_container__LwMt4")
	private WebElement webinarBannerContainer;

	// Banner heading: "1-to-1 Session for"
	@FindBy(css = ".oneToOneBanner_register_for_font__Jywhj")
	private WebElement sessionForHeading;

	// Floating price section (Rs 499 / FREE)
	@FindBy(css = ".oneToOneBanner_floating_banner__G9boG")
	private WebElement floatingPriceSection;

	// "Available via" text label
	@FindBy(css = ".oneToOneBanner_webinar_banner_schedule__3iI8_ > p")
	private WebElement availableViaLabel;

	// Icons for video call/Zoom/other modes (first and/or second SVG)
	@FindBy(css = ".oneToOneBanner_webinar_banner_schedule__3iI8_ svg")
	private WebElement availableViaIcon; // Can be extended to List<WebElement> if multiple

	// "Book Now" button in banner, in registered section
	@FindBy(css = ".oneToOneBanner_registered_section__xvCMu .button-component-container")
	private WebElement bannerBookNowButton;

	// Registered count (3952, for example)
	@FindBy(css = ".oneToOneBanner_registered_dot_section__8P2DJ p")
	private WebElement registeredCount;

	// "Booked" label
	@FindBy(css = ".oneToOneBanner_registered_font__CjHFv")
	private WebElement bookedLabel;

	public OnetoOneGuidance(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Scroll to section if not in view
	public void scrollToSection() {
		scrollToElement(sectionMain);
	}

	// Get all card titles
	public List<String> getCardTitles() {
		return cards.stream().map(card -> card.findElement(By.cssSelector(".Card_contentHead__0JGNl p")).getText())
				.toList();
	}

	// Click "Get Started - It's FREE", switch to new tab, and validate URL
	public boolean clickGetStartedAndValidate(String expectedUrl) {
		String originalHandle = driver.getWindowHandle();
		Set<String> prevTabs = driver.getWindowHandles();

		// Click inside a button which has an <a> tag (open in new tab)
		getStartedBtnLink.click();

		String newTab = null;
		// Wait for new tab
		for (int i = 0; i < 15; i++) {
			Set<String> nextTabs = driver.getWindowHandles();
			if (nextTabs.size() > prevTabs.size()) {
				nextTabs.removeAll(prevTabs);
				newTab = nextTabs.iterator().next();
				break;
			}
			try {
				Thread.sleep(150);
			} catch (InterruptedException ignored) {
			}
		}
		if (newTab == null)
			throw new RuntimeException("No new tab opened for Get Started link!");

		driver.switchTo().window(newTab);
		boolean result = driver.getCurrentUrl().contains(expectedUrl);

		// Validate login page elements
		Portal_LoginPage portalLoginPage = new Portal_LoginPage(driver);
		portalLoginPage.isPortalLoginPage();

		driver.close();
		driver.switchTo().window(originalHandle);
		return result;
	}

	/** Scroll to the webinar banner section */
	public void scrollToWebinarBannerSection() {
		scrollToElement(webinarBannerContainer);
	}

	/** Validate key elements in the webinar banner section are displayed */
	public boolean isWebinarBannerSectionVisible() {
		return webinarBannerContainer.isDisplayed() && sessionForHeading.isDisplayed()
				&& floatingPriceSection.isDisplayed() && availableViaLabel.isDisplayed();
	}

	/** Returns header text ("1-to-1 Session for") */
	public String getSessionForHeadingText() {
		return sessionForHeading.getText();
	}

	/** Returns the price/free text (should contain "Rs 499" and "FREE") */
	public String getFloatingPriceText() {
		return floatingPriceSection.getText();
	}

	/** Get "Available via:" label text */
	public String getAvailableViaText() {
		return availableViaLabel.getText();
	}

	/** Is there an icon/SVG visible in the "Available via" section */
	public boolean isAvailableViaIconVisible() {
		try {
			return availableViaIcon.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/** Get booked/registered count (as String) */
	public String getRegisteredCount() {
		return registeredCount.getText();
	}

	/** Click the "Book Now" button in banner */
	public void clickBannerBookNow() {
		bannerBookNowButton.click();
	}

	/** Get "Booked" label text */
	public String getBookedLabelText() {
		return bookedLabel.getText();
	}
}
