 package Pre_login.Pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.stream.Collectors;

import Pre_login_base.AbstractComponents.basePage;

public class HM_community extends basePage {

	public static class JoinLinkValidationResult {
		public final String expectedState;
		public final String actualStateName;
		public final boolean isWhatsApp;
		public final Exception exception;

		public JoinLinkValidationResult(String expected, String actual, boolean isWA, Exception ex) {
			this.expectedState = expected;
			this.actualStateName = actual;
			this.isWhatsApp = isWA;
			this.exception = ex;
		}
	}

	@FindBy(xpath = "//a[normalize-space()='HM Community']")
	private WebElement communityPagelink;

	@FindBy(xpath = "//div[p[normalize-space(text())='HM Community']]")
	private WebElement communityPageMobileLink;

	@FindBy(xpath = "//img[contains(@src, 'whats_app.png')]")
	private WebElement whatsAppIcon;

	@FindBy(xpath = "//img[contains(@src, 'telegram.png')]")
	private WebElement telegramIcon;

	@FindBy(css = ".sectionone_section_one_btn____cLQ4k")
	private WebElement firstJoinNowBtn;

	@FindBy(css = ".section4_ug_styles_active__hbCqJ, .section4_ug_styles__xKiA3")
	private WebElement ugTab;

	@FindBy(css = ".section4_pg_styles_active__dtyDF, .section4_pg_styles__XhwzW")
	private WebElement pgTab;

	@FindBy(css = ".allInOneComponent_card_title__SLZM9, .allInOneComponent_card_title_pg__yOYrk")
	private WebElement communityCardTitle;

	@FindBy(css = ".allInOneComponent_card_title_state__tKs6I")
	private List<WebElement> stateGroupTitles;

	@FindBy(xpath = "//div[contains(@class, 'joinNowButton_whatsapp_state')]")
	private List<WebElement> stateWhatsAppJoinLinks;

	@FindBy(xpath = "//div[contains(@class, 'joinNowButton_telegram_state')]")
	private List<WebElement> stateTelegramJoinLinks;

	@FindBy(css = "._9vd5._9scr")
	private WebElement stateNamewhatsAppJoin;

	@FindBy(xpath = "//span[@dir='auto']")
	private WebElement stateNameTelegramJoin;

	@FindBy(css = ".custom-select__input")
	private WebElement stateSearchInput;

	public HM_community(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Navigation
	public void goToCommunityPage() {
		clickMoreDropdown();
		scrollToElement(communityPagelink);
		waitForWebElementToAppear(communityPagelink, 8);
		communityPagelink.click();
	}

	public void goToCommunityPageMobile() {
		mobileMenuIcon.click();
		waitForWebElementToAppear(communityPageMobileLink, 8);
		communityPageMobileLink.click();
	}

	// Icon Visibility Checks
	public boolean isWhatsAppIconVisible() {
		try {
			if (!whatsAppIcon.isDisplayed()) {
				mobileMenuIcon.click();
			}
			return whatsAppIcon.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isTelegramIconVisible() {
		try {
			if (!telegramIcon.isDisplayed()) {
				mobileMenuIcon.click();
			}
			return telegramIcon.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Click Join Now and scroll to community section
	public boolean clickFirstJoinNowAndScrollToCommunitySection() {
		scrollToElement(firstJoinNowBtn);
		waitForWebElementToAppear(firstJoinNowBtn, 8);
		firstJoinNowBtn.click();
		try {
			waitForWebElementToAppear(communityCardTitle, 8);
			return communityCardTitle.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// UG/PG tab selection
	public void selectUG() {
		scrollToElement(ugTab);
		if (!ugTab.getAttribute("class").contains("active")) {
			ugTab.click();
		}
	}

	public void selectPG() {
		scrollToElement(pgTab);
		if (!pgTab.getAttribute("class").contains("active")) {
			pgTab.click();
		}
	}

	// Get visible state/community names
	public List<String> getVisibleStateNames() {
		scrollToElement(communityCardTitle);
		return stateGroupTitles.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	// Open each join link, validate displayed group name, and close tab — return
	// results for test assertions
	public List<JoinLinkValidationResult> getJoinLinkValidationResults(boolean isWhatsApp, WebDriver driver) {
		scrollToElement(communityCardTitle);
		List<WebElement> joinLinks = isWhatsApp ? stateWhatsAppJoinLinks : stateTelegramJoinLinks;
		List<String> states = getVisibleStateNames();
		int num = Math.min(joinLinks.size(), states.size());

		List<JoinLinkValidationResult> results = new ArrayList<>();

		for (int i = 0; i < num; i++) {
			WebElement joinLink = joinLinks.get(i);
			String expectedState = states.get(i);
			String actualStateName = null;
			Exception ex = null;
			try {
				scrollToElement(joinLink);
				waitForWebElementToAppear(joinLink, 8);
				wait.until(ExpectedConditions.elementToBeClickable(joinLink));

				// --- KEY: capture handles BEFORE clicking! ---
				String origWindow = driver.getWindowHandle();
				Set<String> oldWindows = driver.getWindowHandles();

				joinLink.click(); // Open new tab

				// Wait for new tab
				String newTab = null;
				for (int j = 0; j < 20; j++) {
					Set<String> handles = driver.getWindowHandles();
					if (handles.size() > oldWindows.size()) {
						handles.removeAll(oldWindows);
						newTab = handles.iterator().next();
						break;
					}
					Thread.sleep(150);
				}
				if (newTab == null)
					throw new RuntimeException("No new tab was opened for: " + expectedState);

				driver.switchTo().window(newTab);

				if (isWhatsApp) {
					waitForWebElementToAppear(stateNamewhatsAppJoin, 8);
					actualStateName = getWhatsAppStateName();
				} else {
					waitForWebElementToAppear(stateNameTelegramJoin, 8);
					actualStateName = getTelegramStateName();
				}

				driver.close(); // close THIS tab immediately
				driver.switchTo().window(origWindow);
			} catch (Exception e) {
				ex = e;
			}
			results.add(new JoinLinkValidationResult(expectedState, actualStateName, isWhatsApp, ex));
		}

		return results;
	}

	// State search
	public void searchByStateName(String stateShortOrFullName) {
		scrollToElement(stateSearchInput);
		stateSearchInput.clear();
		stateSearchInput.sendKeys(stateShortOrFullName);
		stateSearchInput.sendKeys(Keys.ENTER);
	}

	// Get actual displayed names on groups after join
	public String getWhatsAppStateName() {
		scrollToElement(stateNamewhatsAppJoin);
		return stateNamewhatsAppJoin.getText();
	}

	public String getTelegramStateName() {
		scrollToElement(stateNameTelegramJoin);
		return stateNameTelegramJoin.getText();
	}

	public String getCommunityCardTitle() {
		return communityCardTitle.getText();
	}
}
