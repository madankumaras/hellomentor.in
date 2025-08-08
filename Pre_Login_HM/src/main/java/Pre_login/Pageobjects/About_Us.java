package Pre_login.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import Pre_login_base.AbstractComponents.basePage;

public class About_Us extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	// AboutUsPage--web
	@FindBy(xpath = "//a[normalize-space()='About Us']")
	private WebElement aboutUsPage;

	// AboutUsPage--mobile
	@FindBy(xpath = "//p[normalize-space()='About Us']")
	private WebElement aboutUsMobilePage;

	@FindBy(css = ".searchMockComponent_navbar_input_placeholder__tisiU")
	private WebElement mobilesearch;

	@FindBy(id = "header-search-input")
	private WebElement headerSearchInput;

	@FindBy(css = ".searchModal_searchbar_input__1xISu")
	private WebElement searchInputInModal;

	@FindBy(css = ".searchModal_suggestion_section_scroll__RfrS2")
	private WebElement searchSuggestionSection;

	@FindBy(xpath = "//*[name()='path' and contains(@fill-rule,'evenodd')]")
	private WebElement closeSearchSuggestionButton;

	@FindBy(id = "header-login")
	private WebElement loginButton;

	@FindBy(css = ".header_mobile_loginbtn__46zyB")
	private WebElement mobileLoginButton;

	@FindBy(xpath = "//a[normalize-space()='Privacy Policy']")
	private WebElement privacyPolicyLink;

	@FindBy(xpath = "//a[normalize-space()='Referral Policy']")
	private WebElement referralPolicyLink;

	@FindBy(xpath = "//a[normalize-space()='Terms of services']")
	private WebElement termsOfServicesLink;

	@FindBy(xpath = "//a[normalize-space()='Cancellation Policy']")
	private WebElement cancellationPolicyLink;

	@FindBy(xpath = "//a[normalize-space()='FAQ']")
	private WebElement faqLink;

	public About_Us(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// ==== Regular (simple) actions ====

	public void AboutUs() {
		click(aboutUsPage);
	}

	public void AboutUsMobile() {
		click(aboutUsMobilePage);
	}

	public void searchFromHeader(String query) {
		click(headerSearchInput);
		enterText(searchInputInModal, query);
	}

	public void searchFromMobileHeader(String query) {
		mobileMenuIcon.click();
		click(mobilesearch);
		enterText(searchInputInModal, query);
	}

	public void SearchSuggestionCheck() {
		waitForWebElementToAppear(searchSuggestionSection, 8);
		if (searchSuggestionSection.isDisplayed()) {
			closeSearchSuggestionButton.click();
		} else {
			throw new RuntimeException("Search suggestion section not visible!");
		}
	}

	public boolean webPortalLogin(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(loginButton, expectedUrlSubstring);
	}

	public boolean mobilePortalLogin(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(mobileLoginButton, expectedUrlSubstring);
	}

	// ==== Ctrl+Click and Validate Links in New Tab ====
	// Returns true if both title and URL contain expected text and page is not
	// error.

	public boolean validatePrivacyPolicy() {

		return ctrlClickLinkAndValidate(privacyPolicyLink, "Privacy", "privacy");
	}

	public boolean validateReferralPolicy() {

		return ctrlClickLinkAndValidate(referralPolicyLink, "Referral", "referral");
	}

	public boolean validateTermsOfServices() {

		return ctrlClickLinkAndValidate(termsOfServicesLink, "Terms", "madan");
	}

	public boolean validateCancellationPolicy() {

		return ctrlClickLinkAndValidate(cancellationPolicyLink, "Cancellation", "cancellation");
	}

	public boolean validateFAQ() {

		return ctrlClickLinkAndValidate(faqLink, "FAQ", "faq");
	}

	/**
	 * Generic Ctrl+Click method to open link in new tab, validate page, and close
	 * tab. Returns true if title and url contain expected substrings.
	 */

	private boolean ctrlClickLinkAndValidate(WebElement link, String titleKeyword, String urlKeyword) {
		String originalWindow = driver.getWindowHandle();

		// Scroll and wait for link to appear
		scrollToElement(link);
		waitForWebElementToAppear(link, 8);

		// Get href from link
		String href = link.getAttribute("href");
		if (href == null || href.isEmpty()) {
			throw new RuntimeException("Link does not have a valid href!");
		}

		// Save old windows before opening new tab
		Set<String> oldWindows = driver.getWindowHandles();

		// Use JS to open link in new tab
		((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", href);

		// Wait for new tab
		String newTab = null;
		for (int i = 0; i < 20; i++) {
			Set<String> allWindows = driver.getWindowHandles();
			if (allWindows.size() > oldWindows.size()) {
				allWindows.removeAll(oldWindows);
				newTab = allWindows.iterator().next();
				break;
			}
			try {
				Thread.sleep(100);
			} catch (InterruptedException ignored) {
			}
		}

		if (newTab == null)
			throw new RuntimeException("New tab did not open for link!");

		driver.switchTo().window(newTab);
		// System.out.println("Switched to new tab: " + newTab);

		// Wait until title or URL is available
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(webDriver -> !webDriver.getTitle().isEmpty() || webDriver.getCurrentUrl().contains(urlKeyword));

		String pageTitle = driver.getTitle();
		String pageUrl = driver.getCurrentUrl();

		boolean titleOK = pageTitle != null && pageTitle.toLowerCase().contains(titleKeyword.toLowerCase());
		boolean urlOK = pageUrl != null && pageUrl.toLowerCase().contains(urlKeyword.toLowerCase());
		boolean notError = pageTitle != null && !pageTitle.toLowerCase().contains("error")
				&& !pageTitle.toLowerCase().contains("404") && !pageTitle.toLowerCase().contains("500");

		// System.out.println("Tab check: title = " + pageTitle + ", url = " + pageUrl);
		// System.out.println("Validation → titleOK: " + titleOK + ", urlOK: " + urlOK +
		// ", notError: " + notError);

		driver.close();
		driver.switchTo().window(originalWindow);

		return titleOK && urlOK && notError;
	}
}
