package Pre_login.Pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;
import java.time.Duration;

import Pre_login_base.AbstractComponents.basePage;

public class PlansandPricing extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	@FindBy(xpath = "//a[normalize-space()='Plans & Pricing']")
	private WebElement plansAndPricingLink;

	// --- Mobile elements for the Community page ---

	@FindBy(xpath = "//div[p[normalize-space(text())='Plans & Pricing']]")
	private WebElement PlansandPricingPageMobileLink;

	@FindBy(xpath = "//div[@class='PlansCards_plans_navbar_inner__VLt5o']//p[contains(text(),'Free')]")
	private WebElement plansAndPricingmobileFreeLink;

	@FindBy(xpath = "//div[@class='PlansCards_plans_navbar_inner__VLt5o']//p[contains(text(),'Explore')]")
	private WebElement plansAndPricingmobileExploreLink;

	@FindBy(xpath = "//div[@class='PlansCards_plans_navbar_inner__VLt5o']//p[contains(text(),'Achieve')]")
	private WebElement plansAndPricingmobileAchieveLink;

	@FindBy(xpath = "//*[name()='rect' and contains(@y,'0.5')]")
	private WebElement plansAndPricingMobileArrow;

	// UG/PG Plan toggles
	@FindBy(css = ".Section1___ug__5vljb")
	private WebElement ugPlanTab;

	@FindBy(css = ".Section1___pg__6hzOM")
	private WebElement pgPlanTab;

	// Plan cards
	@FindBy(css = ".PlansCards_plan_title__Y_2Hy")
	private List<WebElement> planTitles; // Free, Explore, Achieve

	// UG "Sign Up"/"Buy Now" buttons
	@FindBy(id = "ug-service-plans-free-signup")
	private WebElement ugFreePlanSignUpBtn;

	@FindBy(id = "ug-service-plans-explore-buynow")
	private WebElement ugExplorePlanBuyNowBtn;

	@FindBy(id = "ug-service-plans-achive-buynow")
	private WebElement ugAchievePlanBuyNowBtn;

	// PG "Sign Up"/"Buy Now" buttons (if present)
	@FindBy(id = "pg-service-plans-free-signup")
	private WebElement pgFreePlanSignUpBtn;

	@FindBy(id = "pg-service-plans-explore-buynow")
	private WebElement pgExplorePlanBuyNowBtn;

	@FindBy(id = "pg-service-plans-achive-buynow")
	private WebElement pgAchievePlanBuyNowBtn;

	// “View Details” buttons (usually 3, one per card)
	@FindBy(css = ".PlansCards_plan_explore__Ohmq5")
	private List<WebElement> viewDetailsBtns;

	// Features list (across plans)
	@FindBy(css = ".PlanFeatures_feature_list_item__yTBUX p")
	private List<WebElement> planFeatures;

	// Plan prices (₹.../-, usually per card)
	@FindBy(css = ".PlansCards_mm_offer_price__d_Gkb")
	private List<WebElement> planPrices;

	// Coupon code and offer price (if visible)
	@FindBy(css = ".plansCouponCard_coupon_code__QexUB p")
	private WebElement planCouponCode;

	@FindBy(css = ".plansCouponCard_price_span__tDH9x")
	private List<WebElement> planCouponPrices; // "Get this for ₹3,980"

	// --- MODAL/POPUP for View Details ---
	@FindBy(css = ".PlansModal_modal_outer_container__06VFs")
	private WebElement plansModalOuter;

	@FindBy(css = ".PlansModal_close-icon__IAe74")
	private WebElement plansModalCloseBtn;

	// Modal header
	@FindBy(xpath = "//div[@class='PlansModal_modal_content__fbLe7']//p[@class='PlansCards_plan_title__Y_2Hy']")
	private WebElement modalPlanTitle;

	@FindBy(xpath = "//div[@class='PlansModal_modal_content__fbLe7']//div[@class='PlansCards_mm_plan_subtitle__OjWVU']")
	private WebElement modalPlanSubtitle;

	@FindBy(css = "div[class='PlansModal_modal_content__fbLe7'] div[class='PlansCards_mm_offer_price__d_Gkb']")
	private WebElement modalPlanOfferPrice;

	// Modal Buy Now/Sign up btn both UG and PG
	@FindBy(css = "div[class='PlansModal_modal_content__fbLe7'] div[class='PlansCards_mm_price_container__LV3iK'] div button[class='PlanButton_plan_button_container__7ciYp']")
	private WebElement modalBuyNowBtn;

	// Modal features list
	@FindBy(css = ".PlanModalFeatures_title__YsPSm")
	private List<WebElement> modalFeatureTitles;

	// --- Footer gift/offer/T&C block ---
	@FindBy(css = ".Section1___main__b34fD")
	private WebElement footerGiftOfferSection;

	@FindBy(css = ".Section1___terms__Ycz0E .Section1___text__hE1sD a")
	private WebElement termsAndConditionsLink;

	public PlansandPricing(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Navigates to PlansandPricing via desktop nav link
	public void goToPlansandPricingPage() {
		plansAndPricingLink.click();
	}

	// Navigates to PlansandPricing via mobile nav link
	public void goToPlansandPricingPageMobile() {
		openmobileMenuIcon();
		PlansandPricingPageMobileLink.click();
	}

	// Navigates to PlansandPricing via mobile Free link
	public void goToPlansandPricingPageMobileFree() {
		scrollToElement(plansAndPricingmobileFreeLink);
		plansAndPricingmobileFreeLink.click();
	}


	// Navigates to PlansandPricing via mobile Explore link
	public void goToPlansandPricingPageMobileExplore() {
		scrollToElement(plansAndPricingmobileExploreLink);
		plansAndPricingmobileExploreLink.click();
	}

	// Navigates to PlansandPricing via mobile Achieve link
	public void goToPlansandPricingPageMobileAchieve() {
		scrollToElement(pgPlanTab);
		plansAndPricingmobileAchieveLink.click();
	}

	// Scrolls to the Plans and Pricing page mobile arrow
	public void scrollToPlansandPricingMobileArrow() {
		scrollToElement(plansAndPricingMobileArrow);
		plansAndPricingMobileArrow.click();

	}

	// UG/PG tab controls
	public void selectUG() {
		scrollToElement(ugPlanTab);
		ugPlanTab.click();
	}

	public boolean isPGActive() {
		scrollToElement(pgPlanTab);
		return pgPlanTab.getAttribute("class").contains("pg_active");
	}

	public void selectPG() {
		scrollToElement(pgPlanTab);
		pgPlanTab.click();
	}

	// Titles, features, prices
	public List<String> getPlanTitles() {
		scrollToElements(planTitles);
		return planTitles.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public List<String> getPlanPrices() {
		scrollToElements(planPrices);
		return planPrices.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public List<String> getPlanFeatures() {
		scrollToElements(planFeatures);
		return planFeatures.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public String getPlanCouponCode() {
		try {
			scrollToElements(planPrices);
			return planCouponCode.getText();
		} catch (Exception e) {
			return null;
		}
	}

	public List<String> getCouponPrices() {
		scrollToElements(planCouponPrices);
		return planCouponPrices.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public boolean clickToCopyPopupCouponCode() {
		scrollToElement(planCouponCode);
		try {
			waitForWebElementToAppear(planCouponCode, 8).click();
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	// --- "View Details" Modal handling ---
	/** Click n-th "View Details", wait for modal, returns true if modal visible */
	public boolean openPlanDetailsModal(int planCardIdx) {
		scrollToElements(viewDetailsBtns);
		viewDetailsBtns.get(planCardIdx).click();
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(plansModalOuter));
			return plansModalOuter.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getModalPlanTitle() {
		scrollToElement(modalPlanTitle);
		return modalPlanTitle.getText();
	}

	public String getModalOfferPrice() {
		scrollToElement(modalPlanOfferPrice);
		return modalPlanOfferPrice.getText();
	}

	public List<String> getModalFeatureTitles() {
		scrollToElements(modalFeatureTitles);
		return modalFeatureTitles.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public void closePlanDetailsModal() {
		scrollToElement(plansModalCloseBtn);
		try {
			if (plansModalCloseBtn.isDisplayed())
				plansModalCloseBtn.click();
		} catch (Exception e) {
			plansModalOuter.sendKeys(Keys.ESCAPE);
		}
	}

	// --- Footer and Terms & Conditions ---
	public void scrollToFooterGiftOffer() {
		scrollToElement(footerGiftOfferSection);
	}

	public boolean clickTermsAndConditionsAndValidate(String expectedUrl, String expectedTitle) {
		// String origUrl = driver.getCurrentUrl();
		scrollToElement(termsAndConditionsLink);
		termsAndConditionsLink.click();
		try {
			new WebDriverWait(driver, Duration.ofSeconds(8)).until(ExpectedConditions
					.or(ExpectedConditions.urlContains(expectedUrl), ExpectedConditions.titleContains(expectedTitle)));
			String url = driver.getCurrentUrl();
			String title = driver.getTitle();
			boolean valid = url.contains(expectedUrl) && title.contains(expectedTitle);

			driver.navigate().back();
			return valid;
		} catch (Exception e) {
			driver.navigate().back();
			return false;
		}
	}


	public boolean clickFreeSignUpUGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(ugFreePlanSignUpBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugFreePlanSignUpBtn, expectedUrlSubstring);
	}

	public boolean clickExploreBuyNowUGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(ugExplorePlanBuyNowBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugExplorePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickAchieveBuyNowUGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(ugAchievePlanBuyNowBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugAchievePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickFreeSignUpPGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(pgFreePlanSignUpBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgFreePlanSignUpBtn, expectedUrlSubstring);
	}

	public boolean clickExploreBuyNowPGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(pgExplorePlanBuyNowBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgExplorePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickAchieveBuyNowPGAndValidatePortal(String expectedUrlSubstring) {
		scrollToElement(pgAchievePlanBuyNowBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgAchievePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickFreeSignUpUGAndValidatePortalinModel(String expectedUrlSubstring) {
		scrollToElement(modalBuyNowBtn);
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(modalBuyNowBtn, expectedUrlSubstring);
	}

}
