package Pre_login.Pageobjects;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Pre_login_base.AbstractComponents.basePage;

public class Webinars extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	// webinarsPage--web
	@FindBy(xpath = "//a[normalize-space()='Webinars']")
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
	@FindBy(css = ".section4_tab_heading_font_active__TqBip")
	private WebElement isliveSessionsTabActive;

	@FindBy(id = "tab-1")
	private WebElement questionsAnswersTab;

	@FindBy(id = "tab-2")
	private WebElement pollsTab;

	@FindBy(id = "tab-3")
	private WebElement raiseHandTab;

	// Active tab heading text
	@FindBy(css = ".section4_tab_heading_font_active__TqBip, .section4_tab_heading_font__CZbLs")
	private List<WebElement> tabHeadingTexts;

	// All feature containers (one per tab, in order they appear: Live Sessions,
	// Q&A, Polls, Raise Hand)
	private By activeFeatureContainerBy = By.cssSelector("div[class*='section4_content_section_container']");

	// Visible inner feature tab section
	private By visibleTabSectionBy = By.cssSelector(".section4_content_section__e192m");

	// Child within the visible tab
	private By titleBy = By.cssSelector(".section4_text_content_section__DW132 h4");
	private By mainImageBy = By.cssSelector(".section4_image_section__rTX8A img.section4_webinar_image_left__8Uacy");
	private By gifImageBy = By.cssSelector(".section4_webinar_gif_left__2MpIZ");
	private By featureListBy = By.cssSelector(".section4_minor_list_section__RHFir p");

	// List items present (each <p> under .section4_minor_list_section__RHFir)
	@FindBy(css = ".section4_minor_list_section__RHFir p")
	private List<WebElement> featureListItems;

	// --- Upcoming Webinars OUTER containers ---
	@FindBy(css = ".section6_section_six_container__aG2jN")
	private WebElement upcomingWebinarsSection;

	@FindBy(css = ".section6_heading_section__k6WIV h3")
	private WebElement upcomingWebinarsHeader;

	@FindBy(css = ".section6_heading_section__k6WIV p")
	private WebElement upcomingWebinarsDescription;

	@FindBy(css = ".NewCustomCourse_font_ug__oMoEf")
	private WebElement ugToggle;

	// UG/PG toggle
	@FindBy(xpath = "//div[@class='section6_top_section__SL4D_']//p[@class='NewCustomCourse_active_font_ug___JK_r'][normalize-space()='UG']")
	private WebElement ugToggleActive;

	@FindBy(xpath = "//div[@class='section6_top_section__SL4D_']//p[@class='NewCustomCourse_font_pg__uL5kL'][normalize-space()='PG']")
	private WebElement pgToggle;

	@FindBy(css = ".NewCustomCourse_active_font_pg__GTd5b")
	private WebElement pgToggleActive;

	@FindBy(css = ".section6_no_data_icon_container__jL48R")
	private WebElement noData;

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

	// card BookNow

	@FindBy(css = ".countdownTimer_booking_button__k1nX4")
	private WebElement CardbookNow;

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
		webinarsLink.click();
	}

	public void webinarsMobilePage() {
		openmobileMenuIcon();
		webinarsMobileLink.click();
	}

	/** Checks whether the main webinars section is visible */
	public boolean isTopSectionVisible() {
		scrollToElement(webinarsTopSectionContainer);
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
	public boolean getFeaturesSectionHeader() {
		scrollToElement(featuresSectionHeader);
		return featuresSectionHeader.isDisplayed();
	}

	/** Get section description under heading */
	public boolean getFeaturesSectionDescription() {
		scrollToElement(featuresSectionDescription);
		return featuresSectionDescription.isDisplayed();
	}

	/**
	 * Select the Live Sessions tab
	 * 
	 * @return
	 */
	public boolean isLiveSessionsActive() {
		scrollToElement(isliveSessionsTabActive);
		return isliveSessionsTabActive.getAttribute("class").contains("active");
	}

	/** Select the Questions & Answers tab */
	public void selectQuestionsAnswersTab() {
		scrollToElement(questionsAnswersTab);
		questionsAnswersTab.click();
	}

	/** Select the Interactive Polls tab */
	public void selectPollsTab() {
		scrollToElement(pollsTab);
		pollsTab.click();
	}

	/** Select the Raise Hand tab */
	public void selectRaiseHandTab() {
		scrollToElement(raiseHandTab);
		raiseHandTab.click();
	}

	/** Get currently visible tab headings */
	public List<String> getTabHeadingTexts() {
		scrollToElements(tabHeadingTexts);
		return tabHeadingTexts.stream().map(WebElement::getText).toList();
	}

	public void waitForFeatureTabLoaded(String expectedTitle) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(driver -> {
			try {
				WebElement visibleSection = driver.findElement(visibleTabSectionBy);
				String actualTitle = visibleSection.findElement(titleBy).getText().trim();
				// System.out.println("Waiting for feature tab. Expected: ["
				// + expectedTitle + "] Actual: [" + actualTitle + "]");
				return !actualTitle.isEmpty() && actualTitle.equalsIgnoreCase(expectedTitle.trim());
			} catch (Exception e) {
				return false;
			}
		});
	}

	/**
	 * Wait until a tab's feature container is visible after switching tabs
	 */
	public WebElement getActiveFeatureContainer() {
		return driver.findElement(activeFeatureContainerBy);
	}

	private WebElement getVisibleTabSection() {
		return driver.findElement(visibleTabSectionBy);
	}

	public String getFeatureTitle() {
		try {
			return getVisibleTabSection().findElement(titleBy).getText().trim();
		} catch (Exception e) {
			return "";
		}
	}

	public boolean isFeatureMainImageVisible() {
		try {
			return getVisibleTabSection().findElement(mainImageBy).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isFeatureGifImageVisible() {
		try {
			return getVisibleTabSection().findElement(gifImageBy).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public List<String> getFeatureListItems() {
		try {
			return getVisibleTabSection().findElements(featureListBy).stream().map(WebElement::getText).toList();
		} catch (Exception e) {
			return List.of();
		}
	}

	// Returns the icon WebElement from the visible tab section
	public boolean isCurrentTabIconVisible() {
		List<WebElement> tabSections = driver
				.findElements(By.cssSelector(".section4_tab_section_container__teqdU > div"));
		for (WebElement tab : tabSections) {
			List<WebElement> activeHeadings = tab
					.findElements(By.cssSelector("p.section4_tab_heading_font_active__TqBip"));
			if (!activeHeadings.isEmpty()) {
				// This tab is active
				WebElement icon = tab.findElement(By.cssSelector(".section4_web_icon_style__Yr9N4"));
				return icon.isDisplayed();
			}
		}
		return false;
	}

	/** Scroll to the Upcoming Webinars section */
	public void scrollToUpcomingSection() {
		scrollToElement(upcomingWebinarsSection);
	}

	/** Get section heading and description */
	public boolean UpcomingHeaderisDisplayed() {
		return upcomingWebinarsHeader.isDisplayed();
	}

	public boolean UpcomingDescriptionscrollToUpcomingSection() {
		return upcomingWebinarsDescription.isDisplayed();
	}

	/** Switch to PG (calls click on toggle) */
	public void selectPG() {
		scrollToElement(pgToggle);
		pgToggle.click();
	}

	public void selectUG() {
		scrollToElement(ugToggle);
		ugToggle.click();
	}

	/** Is UG toggle active? */
	public boolean isUGActive() {
		scrollToElement(ugToggleActive);
		return ugToggleActive.getAttribute("class").contains("active");
	}

	/** Is PG toggle active? */
	public boolean isPGActive() {
		scrollToElement(pgToggleActive);
		return pgToggleActive.getAttribute("class").contains("active");
	}

	public boolean NoData() {
		return noData.isDisplayed();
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
		scrollToElements(webinarCards);
		return webinarCards;
	}

	/** Get number of webinar cards visible */
	public int getVisibleWebinarCardCount() {
		scrollToElements(webinarCards);
		return webinarCards.size();
	}

	/** Read main details for a given card index */
	public String getWebinarTitle(int idx) {
		scrollToElements(webinarCards);
		return webinarCards.get(idx).findElement(cardTitle).getText();
	}

	public String getWebinarDate(int idx) {
		scrollToElements(webinarCards);
		return webinarCards.get(idx).findElement(cardDate).getText();
	}

	public String getWebinarTime(int idx) {
		scrollToElements(webinarCards);
		return webinarCards.get(idx).findElement(cardTime).getText();
	}

	public String getWebinarDesc(int idx) {
		scrollToElements(webinarCards);
		return webinarCards.get(idx).findElement(cardDesc).getText();
	}

	public String getWebinarPriceBanner(int idx) {
		scrollToElements(webinarCards);
		return webinarCards.get(idx).findElement(cardPriceBanner).getText();
	}

	public boolean isWebinarImageVisibleAndValid(int idx) {
		scrollToElements(webinarCards);
		WebElement imgElement = webinarCards.get(idx).findElement(cardImage);

		// 1. Check if image is displayed
		if (!imgElement.isDisplayed()) {
			return false;
		}

		// 2. Check if the image URL is valid (HTTP 2xx)
		String imageUrl = imgElement.getAttribute("src");
		try {
			// Use URI.create() to avoid deprecated URL(String) constructor
			URL url = java.net.URI.create(imageUrl).toURL();
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("HEAD"); // faster than GET
			connection.setConnectTimeout(5000); // 5s timeout
			connection.setReadTimeout(5000); // 5s timeout
			connection.connect();

			int responseCode = connection.getResponseCode();
			return (responseCode >= 200 && responseCode < 400);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public Dimension getWebinarImageSize(int idx) {
		scrollToElements(webinarCards);
		WebElement imgElement = webinarCards.get(idx).findElement(cardImage);
		return imgElement.getSize();
	}

	public boolean isCountdownVisible(int idx) {
		try {
			return webinarCards.get(idx).findElement(cardCountdown).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	/** Click Book Now for a specific webinar card */
	public boolean ValidateBookNowonCard(int idx, String expectedUrlSubstring) {

		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(CardbookNow, expectedUrlSubstring);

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