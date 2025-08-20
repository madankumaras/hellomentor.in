package Pre_login.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;

import java.util.List;

import Pre_login_base.AbstractComponents.basePage;

public class OnetoOneGuidance extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	@FindBy(xpath = "//a[normalize-space()='One to One NEET Guidance']")
	private WebElement oneToOneNeetGuidanceLink;

	@FindBy(xpath = "//a[normalize-space()='FAQ']")
	private WebElement faqLink;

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

	// 11th section

	@FindBy(css = ".section11_sectionten_container__H4bnG")
	private WebElement sectionModel;

	@FindBy(id = "onetoone-sectionten-booksession")
	private WebElement BookNowbtn;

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

	public void OnetoOnePage() {
		scrollToElement(faqLink);
		waitForWebElementToAppear(faqLink, 8);
		click(oneToOneNeetGuidanceLink);
	}

	public WebElement bookNowbtn() {
		return bookNowButton;
	}

	// Click "Get Started - It's FREE", switch to new tab, and validate URL
	public boolean webPortalLogin(String expectedUrlSubstring) {
		scrollToElement(PortalloginButton);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(PortalloginButton, expectedUrlSubstring);
	}

	// Get all card titles
	public List<String> getCardTitles() {
		scrollToElement(sectionMain);
		return cards.stream().map(card -> card.findElement(By.cssSelector(".Card_contentHead__0JGNl p")).getText())
				.toList();
	}

	// Click "Get Started - It's FREE", switch to new tab, and validate URL
	public boolean PortalLogin(String expectedUrlSubstring) {
		scrollToElement(getStartedBtnLink);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(getStartedBtnLink, expectedUrlSubstring);
	}

	// 11th Section

	public boolean eleventhSection() {
		scrollToElement(sectionModel);
		return sectionModel.isDisplayed();
	}

	public WebElement Booknow() {
		return BookNowbtn;
	}

	/** Validate key elements in the webinar banner section are displayed */
	public boolean isWebinarBannerSectionVisible() {
		scrollToElement(webinarBannerContainer);
		return webinarBannerContainer.isDisplayed() && sessionForHeading.isDisplayed()
				&& floatingPriceSection.isDisplayed();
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

	/**
	 * Click the "Book Now" button in banner
	 * 
	 * @return
	 */
	public WebElement BannerBookNow() {
		return bannerBookNowButton;
	}

	/** Get "Booked" label text */
	public String getBookedLabelText() {
		return bookedLabel.getText();
	}
}
