package Pre_login.Pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import Pre_login_base.AbstractComponents.basePage;

public class MoreDropdownPage extends basePage {

	// ---- Desktop More dropdown links ----
	@FindBy(xpath = "//a[normalize-space()='PG Seminars']")
	private WebElement pgSeminarsLink;

	@FindBy(xpath = "//a[normalize-space()='UG Seminars']")
	private WebElement ugSeminarsLink;

	@FindBy(xpath = "//a[normalize-space()='Uk Pathway']")
	private WebElement ukPathwayLink;

	@FindBy(xpath = "//a[@class='routesComponent_more__navlink__v75_x' and text()='News & Blogs']")
	private WebElement newsAndBlogsLink;

	@FindBy(xpath = "//a[normalize-space()='Refer And Earn']")
	private WebElement referAndEarnLink;

	@FindBy(xpath = "//a[@class='routesComponent_more__navlink__v75_x'][normalize-space()='MBBS Abroad']")
	private WebElement mbbsAbroadLink;

	@FindBy(xpath = "//a[@class='routesComponent_more__navlink__v75_x'][normalize-space()='Partnership']")
	private WebElement partnershipLink;

	@FindBy(xpath = "//a[@class='routesComponent_more__navlink__v75_x'][normalize-space()='Careers']")
	private WebElement careersLink;

	// ---- Mobile More dropdown links ----
	@FindBy(xpath = "//p[text()='PG Seminars']")
	private WebElement mobilePgSeminarsLink;

	@FindBy(xpath = "//p[text()='UG Seminars']")
	private WebElement mobileUgSeminarsLink;

	@FindBy(xpath = "//p[text()='UK Pathway']")
	private WebElement mobileUkPathwayLink;

	@FindBy(xpath = "//p[text()='News & Blogs']")
	private WebElement mobileNewsAndBlogsLink;

	@FindBy(xpath = "//p[text()='Refer & Earn']")
	private WebElement mobileReferAndEarnLink;

	@FindBy(xpath = "//p[text()='MBBS Abroad']")
	private WebElement mobileMbbAbroadLink;

	@FindBy(xpath = "//p[text()='Partnership']")
	private WebElement mobilePartnershipLink;

	@FindBy(xpath = "//p[text()='Careers']")
	private WebElement mobileCareersLink;

	public MoreDropdownPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// ---- Generic “click and validate” utility for web (opens new tab) ----
	private boolean clickLinkAndValidate(WebElement link, String expectedUrlKeyword, String expectedTitleKeyword) {
		String originalWindow = driver.getWindowHandle();

		scrollToElement(link);
		waitForWebElementToAppear(link, 8);

		String href = link.getAttribute("href");
		if (href == null || href.isEmpty()) {
			throw new RuntimeException("Link does not have a valid href!");
		}

		Set<String> oldWindows = driver.getWindowHandles();

		((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", href);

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

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(
				webDriver -> !webDriver.getTitle().isEmpty() || webDriver.getCurrentUrl().contains(expectedUrlKeyword));

		String pageTitle = driver.getTitle();
		String pageUrl = driver.getCurrentUrl();

		boolean titleOK = pageTitle != null && pageTitle.toLowerCase().contains(expectedTitleKeyword.toLowerCase());
		boolean urlOK = pageUrl != null && pageUrl.toLowerCase().contains(expectedUrlKeyword.toLowerCase());
		boolean notError = pageTitle != null && !pageTitle.toLowerCase().contains("error")
				&& !pageTitle.toLowerCase().contains("404") && !pageTitle.toLowerCase().contains("500");

		driver.close();
		driver.switchTo().window(originalWindow);

		return titleOK && urlOK && notError;
	}

	// ---- Generic “click and validate” utility for mobile (click, navigate back)
	// ----
	private boolean clickAndValidateMobileNavigation(WebElement element, String expectedUrlKeyword,
			String expectedTitleKeyword) throws InterruptedException {
		scrollToElement(element);
		waitForWebElementToAppear(element, 8);

		element.click();

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(webDriver -> webDriver.getTitle().toLowerCase().contains(expectedTitleKeyword.toLowerCase())
						|| webDriver.getCurrentUrl().toLowerCase().contains(expectedUrlKeyword.toLowerCase()));

		String pageTitle = driver.getTitle();
		String pageUrl = driver.getCurrentUrl();

		boolean titleOK = pageTitle != null && pageTitle.toLowerCase().contains(expectedTitleKeyword.toLowerCase());
		boolean urlOK = pageUrl != null && pageUrl.toLowerCase().contains(expectedUrlKeyword.toLowerCase());
		boolean notError = pageTitle != null && !pageTitle.toLowerCase().contains("error")
				&& !pageTitle.toLowerCase().contains("404") && !pageTitle.toLowerCase().contains("500");

		driver.navigate().back();

		// Small wait for UI to stabilize after back navigation
		Thread.sleep(500);

		return titleOK && urlOK && notError;
	}

	// ---- Desktop actions ----

	public boolean openPGSeminarsAndValidate() {
		return clickLinkAndValidate(pgSeminarsLink, "pg-seminars", "sem");
	}

	public boolean openUGSeminarsAndValidate() {
		return clickLinkAndValidate(ugSeminarsLink, "seminars", "sem");
	}

	public boolean openUKPathwayAndValidate() {
		return clickLinkAndValidate(ukPathwayLink, "uk-pathway", "uk");
	}

	public boolean openNewsAndBlogsAndValidate() {
		return clickLinkAndValidate(newsAndBlogsLink, "news", "news");
	}

	public boolean openReferAndEarnAndValidate() {
		return clickLinkAndValidate(referAndEarnLink, "refer", "refer");
	}

	public boolean openMbbsAbroadAndValidate() {
		return clickLinkAndValidate(mbbsAbroadLink, "abroad", "mbbs");
	}

	public boolean openPartnershipAndValidate() {
		return clickLinkAndValidate(partnershipLink, "partnership", "partner");
	}

	public boolean openCareersAndValidate() {
		return clickLinkAndValidate(careersLink, "careers", "career");
	}

	// ---- Mobile wrapper actions that reopen menus before validation ----

	public boolean openMobileUKPathwayAndValidateWithMenu() throws InterruptedException {
		openMobileMore();
		return clickAndValidateMobileNavigation(mobileUkPathwayLink, "uk-pathway", "uk");
	}

	public boolean openMobileReferAndEarnAndValidateWithMenu() throws InterruptedException {
		openMobileMore();
		return clickAndValidateMobileNavigation(mobileReferAndEarnLink, "refer", "refer");
	}

	public boolean openMobileMbbsAbroadAndValidateWithMenu() throws InterruptedException {
		openMobileMore();
		return clickAndValidateMobileNavigation(mobileMbbAbroadLink, "abroad", "mbbs");
	}

	public boolean openMobilePartnershipAndValidateWithMenu() throws InterruptedException {
		openMobileMore();
		return clickAndValidateMobileNavigation(mobilePartnershipLink, "partnership", "partner");
	}

	public boolean openMobileCareersAndValidateWithMenu() throws InterruptedException {
		openMobileMore();
		return clickAndValidateMobileNavigation(mobileCareersLink, "careers", "career");
	}

	// ---- Mobile Events submenu wrapper links ----

	public boolean openMobilePGSeminarsAndValidateViaEvents() throws InterruptedException {
		openMobileEvents(); // uses basePage's method that opens hamburger and clicks Events
		return clickAndValidateMobileNavigation(mobilePgSeminarsLink, "pg-seminars", "sem");
	}

	public boolean openMobileUGSeminarsAndValidateViaEvents() throws InterruptedException {
		openMobileEvents();
		return clickAndValidateMobileNavigation(mobileUgSeminarsLink, "seminars", "sem");
	}

	// ---- Mobile News & Blogs wrapper ----

	public boolean openMobileNewsAndBlogsAndValidateWithMenu() throws InterruptedException {
		return clickAndValidateMobileNavigation(mobileNewsAndBlogsLink, "news", "news");
	}

}
