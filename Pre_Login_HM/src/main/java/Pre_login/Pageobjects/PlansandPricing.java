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

	@FindBy(xpath = "div[class='PlansModal_modal_content__fbLe7'] div[class='PlansCards_mm_offer_price__d_Gkb']")
	private WebElement modalPlanOfferPrice;

	// Modal Buy Now/Sign Up
	@FindBy(css = "//div[@class='PlansModal_modal_content__fbLe7']//div//button[@class='PlanButton_plan_button_container__7ciYp']")
	private WebElement modalActionBtn;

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
		PlansandPricingPageMobileLink.click();
	}
	
	// Navigates to PlansandPricing via mobile Free link
	public void goToPlansandPricingPageMobileFree() {
		plansAndPricingmobileFreeLink.click();
	}
	
	// Navigates to PlansandPricing via mobile Explore link
	public void goToPlansandPricingPageMobileExplore() {
		plansAndPricingmobileExploreLink.click();
	}
	// Navigates to PlansandPricing via mobile Achieve link
	public void goToPlansandPricingPageMobileAchieve() {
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

	public void selectPG() {
		scrollToElement(pgPlanTab);
		pgPlanTab.click();
	}

	// Titles, features, prices
	public List<String> getPlanTitles() {
		return planTitles.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public List<String> getPlanPrices() {
		return planPrices.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public List<String> getPlanFeatures() {
		return planFeatures.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	public String getPlanCouponCode() {
		try {
			return planCouponCode.getText();
		} catch (Exception e) {
			return null;
		}
	}

	public List<String> getCouponPrices() {
		return planCouponPrices.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	// --- "View Details" Modal handling ---
	/** Click n-th "View Details", wait for modal, returns true if modal visible */
	public boolean openPlanDetailsModal(int planCardIdx) {
		viewDetailsBtns.get(planCardIdx).click();
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(plansModalOuter));
			return plansModalOuter.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void closePlanDetailsModal() {
		try {
			if (plansModalCloseBtn.isDisplayed())
				plansModalCloseBtn.click();
		} catch (Exception e) {
			plansModalOuter.sendKeys(Keys.ESCAPE);
		}
	}

	public String getModalPlanTitle() {
		return modalPlanTitle.getText();
	}

	public String getModalOfferPrice() {
		return modalPlanOfferPrice.getText();
	}

	public List<String> getModalFeatureTitles() {
		return modalFeatureTitles.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	// --- Footer and Terms & Conditions ---
	public void scrollToFooterGiftOffer() {
		scrollToElement(footerGiftOfferSection);
	}

	public boolean clickTermsAndConditionsAndValidate(String expectedUrl, String expectedTitle) {
		//String origUrl = driver.getCurrentUrl();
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
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugFreePlanSignUpBtn, expectedUrlSubstring);
	}

	public boolean clickExploreBuyNowUGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugExplorePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickAchieveBuyNowUGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(ugAchievePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickFreeSignUpPGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgFreePlanSignUpBtn, expectedUrlSubstring);
	}

	public boolean clickExploreBuyNowPGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgExplorePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickAchieveBuyNowPGAndValidatePortal(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(pgAchievePlanBuyNowBtn, expectedUrlSubstring);
	}

	public boolean clickFreeSignUpUGAndValidatePortalinModel(String expectedUrlSubstring) {
		return portalLogin.clickPlanBuyOrSignUpAndValidatePortal(modalActionBtn, expectedUrlSubstring);
	}

}
