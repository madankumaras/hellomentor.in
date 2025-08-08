package Pre_login.Pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Pre_login_base.AbstractComponents.basePage;

public class Webinars extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	// webinarsPage--web
	@FindBy(css = ".routesComponent_navbar_active_navlink__AQOZi")
	private WebElement webinarsLink;

	// webinarsPage--mobile
	@FindBy(xpath = "//p[normalize-space()='Webinars']")
	private WebElement webinarsMobileLink;

	// --- MAIN SECTION OUTER CONTAINER ---
	@FindBy(css = ".section1_webinar_top_section_container__q98Vx")
	private WebElement webinarsTopSectionContainer;

	// --- LEFT SIDE: LIVE BADGE ---
	@FindBy(css = ".section1_live_webinar_section__rWNKj")
	private WebElement liveBadgeLabel;

	// --- LEFT SIDE: LIVE blue dot ---
	@FindBy(css = ".section1_blue_dot__NKxUq")
	private WebElement liveBlueDot;

	// --- Main Heading: Attend India's Best NEET Counselling Webinar ---
	@FindBy(css = ".section1_webinar_heading_section__h8CuW")
	private WebElement webinarHeading;

	// --- Main Description under heading ---
	@FindBy(css = ".section1_webinar_desc__cnabm")
	private WebElement webinarMainDescription;

	@FindBy(css = ".section1_date_section__We_24")
	private WebElement webinarDateSection;

	@FindBy(css = ".section1_time_section__GXVBE")
	private WebElement webinarTimeSection;

	@FindBy(id = "webinar-herosection-register")
	private WebElement webinarRegisterButton;

// --- Section 2 container ---
	@FindBy(css = ".section4_section_four_container__Y_ifs")
	private WebElement featuresSectionContainer;

	// Section Heading
	@FindBy(css = ".section4_heading_section__lMqhE h3")
	private WebElement featuresSectionHeader;

	@FindBy(css = ".section4_heading_section__lMqhE p")
	private WebElement featuresSectionDescription;

	// --- Tabs ---
	// Each tab clickable area (order: Live Sessions, Q&A, Polls, Raise Hand & Ask)
	@FindBy(id = "tab-0")
	private WebElement liveSessionsTab;

	@FindBy(id = "tab-1")
	private WebElement questionsAnswersTab;

	@FindBy(id = "tab-2")
	private WebElement pollsTab;

	@FindBy(id = "tab-3")
	private WebElement raiseHandTab;

	// Active tab heading text
	@FindBy(css = ".section4_tab_heading_font_active__TqBip, .section4_tab_heading_font__CZbLs")
	private List<WebElement> tabHeadingTexts;

	// --- Content by tab ---
	// Main subsection left image (visible in chosen tab)
	@FindBy(css = ".section4_content_section_container__D87zu .section4_image_section__rTX8A img.section4_webinar_image_left__8Uacy")
	private WebElement featureMainImage;

	// GIF image left (if present)
	@FindBy(css = ".section4_content_section_container__D87zu .section4_webinar_gif_left__2MpIZ")
	private WebElement featureGifImage;

	// Feature text title (per tab), e.g. "Master NEET Exam & Counselling in 60
	// minutes!"
	@FindBy(css = ".section4_text_content_section__DW132 h4")
	private WebElement featureTitle;

	// List items present (each <p> under .section4_minor_list_section__RHFir)
	@FindBy(css = ".section4_minor_list_section__RHFir p")
	private List<WebElement> featureListItems;

	@FindBy(css = ".section4_web_icon_style__Yr9N4")
	private List<WebElement> tabHeadingIcon; // All 4 tab headings

	// --- Upcoming Webinars OUTER containers ---
	@FindBy(css = ".section6_section_six_container__aG2jN")
	private WebElement upcomingWebinarsSection;

	@FindBy(css = ".section6_heading_section__k6WIV h3")
	private WebElement upcomingWebinarsHeader;

	@FindBy(css = ".section6_heading_section__k6WIV p")
	private WebElement upcomingWebinarsDescription;

	// UG/PG toggle
	@FindBy(xpath = "//div[@class='section6_top_section__SL4D_']//p[@class='NewCustomCourse_active_font_ug___JK_r'][normalize-space()='UG']")
	private WebElement ugToggleActive;

	@FindBy(xpath = "//div[@class='section6_top_section__SL4D_']//p[@class='NewCustomCourse_font_pg__uL5kL'][normalize-space()='PG']")
	private WebElement pgToggle;

	// Filter bar buttons
	@FindBy(css = ".SmoothButton_btns__rIv68")
	private List<WebElement> webinarFilterButtons;

	// --- Webinar sliding cards ---
	@FindBy(css = ".upcomingMainSection_single_card__l90EW")
	private List<WebElement> webinarCards;

	@FindBy(css = ".upcomingMainSection_prev_arrow__4D30V")
	private WebElement upcomingWebinarsPrevArrow;

	@FindBy(css = ".upcomingMainSection_next_arrow__AKsC4")
	private WebElement upcomingWebinarsNextArrow;

	// -- Per card (use these as local finds in your methods or combine with
	// .findElement) --
	// Image
	private By cardImage = By.cssSelector(".upcomingMainSection_single_card_image__BC4e0");
	// Title
	private By cardTitle = By.cssSelector(".upcomingMainSection_webinar_details_section__z4Ef2 h4");
	// Date, Time
	private By cardDate = By.cssSelector(".upcomingMainSection_date_section__vKLq3 p");
	private By cardTime = By.cssSelector(".upcomingMainSection_time_section__tg5T2 p");
	// Description
	private By cardDesc = By.cssSelector(".upcomingMainSection_webinar_desc__NNDQY");
	// Price/FREE
	private By cardPriceBanner = By.cssSelector(".countdownTimer_floating_banner__h6_ym");
	// Book Now button
	private By cardBookNowBtn = By.cssSelector(".countdownTimer_booking_button__k1nX4");
	// Countdown timer
	private By cardCountdown = By.cssSelector(".countdownTimer_counter__8UjN7");

	// --- Webinar banner container ---
	@FindBy(css = ".webinarBanner_webinar_banner_container__Pmpu5")
	private WebElement webinarBannerContainer;

	// "Register for" text
	@FindBy(css = ".webinarBanner_register_for_font__IMSEx")
	private WebElement registerForLabel;

	// Price and Free banners
	@FindBy(css = ".webinarBanner_floating_banner__X0jbL .webinarBanner_price_caught___VpmU")
	private WebElement priceLabel;

	@FindBy(css = ".webinarBanner_floating_banner__X0jbL .webinarBanner_free_font__mlQpL")
	private WebElement freeLabel;

	// Date and time (Details section)
	@FindBy(css = ".webinarBanner_webinar_banner_schedule__2hr5I .webinarBanner_schedule_font__z1f_j:nth-of-type(2)")
	private WebElement dateLabel;

	@FindBy(css = ".webinarBanner_webinar_banner_schedule__2hr5I .webinarBanner_schedule_font__z1f_j:nth-of-type(3)")
	private WebElement timeLabel;

	// Registered count and label
	@FindBy(css = ".webinarBanner_registered_dot_section__H88u_ p")
	private WebElement registeredCount;

	@FindBy(css = ".webinarBanner_registered_font__rRjFB")
	private WebElement registeredLabel;

	// "Register Now!" button
	@FindBy(id = "webinar-banner-register")
	private WebElement registerNowBtn;

	public Webinars(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public void webinarsPage() {
		click(webinarsLink);
	}

	public void webinarsMobilePage() {
		click(webinarsMobileLink);
	}

	/** Checks whether the main webinars section is visible */
	public boolean isTopSectionVisible() {
		return webinarsTopSectionContainer.isDisplayed();
	}

	/** Gets the "LIVE" label text */
	public String getLiveBadgeLabel() {
		return liveBadgeLabel.getText();
	}

	/** Checks if the blue dot (indicating live) is displayed */
	public boolean isLiveBlueDotVisible() {
		return liveBlueDot.isDisplayed();
	}

	/** Gets the main heading text */
	public String getHeaderText() {
		return webinarHeading.getText();
	}

	/** Gets the description text under the heading */
	public String getMainDescription() {
		return webinarMainDescription.getText();
	}

	/** Gets the date of the webinar */
	public String getWebinarDate() {
		return webinarDateSection.getText();
	}

	/** Gets the time of the webinar */
	public String getWebinarTime() {
		return webinarTimeSection.getText();
	}

	/** Clicks the register button for the webinar */

	public boolean clickFreeSignUpPGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(webinarRegisterButton, expectedUrlSubstring);
	}

	/** Scroll to the main Features section */
	public void scrollToFeaturesSection() {
		scrollToElement(featuresSectionContainer);
	}

	/** Get section heading ("Features to Enhance Your Experience") */
	public String getFeaturesSectionHeader() {
		return featuresSectionHeader.getText();
	}

	/** Get section description under heading */
	public String getFeaturesSectionDescription() {
		return featuresSectionDescription.getText();
	}

	/** Select the Live Sessions tab */
	public void selectLiveSessionsTab() {
		liveSessionsTab.click();
	}

	/** Select the Questions & Answers tab */
	public void selectQuestionsAnswersTab() {
		questionsAnswersTab.click();
	}

	/** Select the Interactive Polls tab */
	public void selectPollsTab() {
		pollsTab.click();
	}

	/** Select the Raise Hand tab */
	public void selectRaiseHandTab() {
		raiseHandTab.click();
	}

	/** Get currently visible tab headings */
	public List<String> getTabHeadingTexts() {
		return tabHeadingTexts.stream().map(WebElement::getText).toList();
	}

	/** Get the main feature title (per tab) */
	public String getFeatureTitleText() {
		return featureTitle.getText();
	}

	/** Get all visible feature list bullet points */
	public List<String> getFeatureListItems() {
		return featureListItems.stream().map(WebElement::getText).toList();
	}

	/** Check if the main image for the tab is visible */
	public boolean isFeatureMainImageVisible() {
		try {
			return featureMainImage.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/** Check if the GIF image for the tab is visible */
	public boolean isFeatureGifImageVisible() {
		try {
			return featureGifImage.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/** Get all tab heading icons */
	public List<Boolean> getTabHeadingIcons() {
		return tabHeadingIcon.stream().map(WebElement::isDisplayed).toList();

	}

	/** Scroll to the Upcoming Webinars section */
	public void scrollToUpcomingSection() {
		scrollToElement(upcomingWebinarsSection);
	}

	/** Get section heading and description */
	public String getUpcomingHeader() {
		return upcomingWebinarsHeader.getText();
	}

	public String getUpcomingDescription() {
		return upcomingWebinarsDescription.getText();
	}

	/** Switch to PG (calls click on toggle) */
	public void selectPG() {

		pgToggle.click();
	}

	/** Is UG toggle active? */
	public boolean isUGActive() {
		return ugToggleActive.getAttribute("class").contains("active");
	}

	/** Filter selectors (e.g., "All", "Karnataka") */
	public void selectWebinarFilterByName(String name) {
		for (WebElement btn : webinarFilterButtons) {
			if (btn.getText().equalsIgnoreCase(name)) {
				btn.click();
				break;
			}
		}
	}

	public void clickUpcomingWebinarsPrevArrow() {
		scrollToElement(upcomingWebinarsPrevArrow);
		upcomingWebinarsPrevArrow.click();
	}

	public void clickUpcomingWebinarsNextArrow() {
		scrollToElement(upcomingWebinarsNextArrow);
		upcomingWebinarsNextArrow.click();
	}

	/** Get all visible webinar cards */
	public List<WebElement> getWebinarCards() {
		return webinarCards;
	}

	/** Get number of webinar cards visible */
	public int getVisibleWebinarCardCount() {
		return webinarCards.size();
	}

	/** Read main details for a given card index */
	public String getWebinarTitle(int idx) {
		return webinarCards.get(idx).findElement(cardTitle).getText();
	}

	public String getWebinarDate(int idx) {
		return webinarCards.get(idx).findElement(cardDate).getText();
	}

	public String getWebinarTime(int idx) {
		return webinarCards.get(idx).findElement(cardTime).getText();
	}

	public String getWebinarDesc(int idx) {
		return webinarCards.get(idx).findElement(cardDesc).getText();
	}

	public String getWebinarPriceBanner(int idx) {
		return webinarCards.get(idx).findElement(cardPriceBanner).getText();
	}

	public boolean isWebinarImageVisible(int idx) {
		return webinarCards.get(idx).findElement(cardImage).isDisplayed();
	}

	public boolean isCountdownVisible(int idx) {
		try {
			return webinarCards.get(idx).findElement(cardCountdown).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/** Click Book Now for a specific webinar card */
	public void clickBookNowOnWebinar(int idx) {
		webinarCards.get(idx).findElement(cardBookNowBtn).click();
	}

	/** Scrolls to the banner section */
	public void scrollToBannerSection() {
		scrollToElement(webinarBannerContainer);
	}

	/** Gets date and time texts (for non-empty validation) */
	public String getDateText() {
		return dateLabel.getText();
	}

	public String getTimeText() {
		return timeLabel.getText();
	}

	/** Gets the number of registered users as a parsed integer */
	public int getRegisteredUserCount() {
		return Integer.parseInt(registeredCount.getText().trim());
	}

	/** Clicks the "Register Now!" button (returns true if no exceptions) */

	public boolean clickRegisterNow(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(registerNowBtn, expectedUrlSubstring);
	}

	/** Checks if the section and main labels are visible */
	public boolean isBannerSectionVisible() {
		return webinarBannerContainer.isDisplayed() && registerForLabel.isDisplayed() && priceLabel.isDisplayed()
				&& freeLabel.isDisplayed();
	}
}
