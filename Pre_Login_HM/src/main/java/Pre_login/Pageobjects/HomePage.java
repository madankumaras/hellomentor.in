package Pre_login.Pageobjects;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Pre_login_base.AbstractComponents.basePage;

public class HomePage extends basePage {

	Portal_LoginPage portalLogin = new Portal_LoginPage(driver);

	@FindBy(xpath = "//button[@id='home-landingsection-booksession']")
	private WebElement homePagebookSessionButton;

	@FindBy(id = "home-rank-predictor-submit")
	private WebElement rankPredictorButton;

	@FindBy(id = "home-neetbooster-modal-viewmore")
	private WebElement neetBoosterViewMoreButton;

	@FindBy(id = "home-whychoose-webinarhighlight-viewmore")
	private WebElement webinarHighlightViewMoreButton;

	@FindBy(id = "home-statistical-analysis-viewmore")
	private WebElement statisticalAnalysisViewMoreButton;

	// ==== PAST YEAR COMPETITION - STATISTICAL ANALYSIS COMPONENT =====

	// UG and PG toggle buttons
	@FindBy(xpath = "//button[contains(text(), 'UG')]")
	private WebElement ugToggleButton;

	@FindBy(xpath = "//button[contains(text(), 'PG')]")
	private WebElement pgToggleButton;

	// Which toggle is active? ("courseSwitchUI_active__C1uzj" class)
	@FindBy(xpath = "//button[contains(text(),'UG')][contains(@class,'courseSwitchUI_active__C1uzj')]")
	private WebElement ugToggleActive;

	@FindBy(xpath = "//button[contains(text(),'PG')][contains(@class,'courseSwitchUI_active__C1uzj')]")
	private WebElement pgToggleActive;

	// Bar chart container/canvas
	@FindBy(css = ".barChart_bar_chart_canvas___pnA8 canvas")
	private WebElement barChartCanvas;

	// Select Years dropdown (optional, for UI flow)
	@FindBy(css = ".barChart_select_year__lnska")
	public WebElement selectYearsDropDown;

	// All filter checkboxes
	@FindBy(xpath = "//input[@type='checkbox']")
	private List<WebElement> statFilterCheckboxes;

	// All filter checkbox labels (for asserting correct text)
	@FindBy(xpath = "//input[@type='checkbox']/following-sibling::label")
	private List<WebElement> statCheckBoxLabels;

	// Constructor
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public WebElement bookSessionButton() {
		return homePagebookSessionButton;
	}

	// Click UG/PG toggle
	public void selectUG() {
		scrollToElement(ugToggleButton);
		if (!ugToggleButton.getAttribute("class").contains("courseSwitchUI_active__C1uzj")) {
			ugToggleButton.click();
		}
	}

	public void selectPG() {
		scrollToElement(pgToggleButton);
		if (!pgToggleButton.getAttribute("class").contains("courseSwitchUI_active__C1uzj")) {
			pgToggleButton.click();
		}
	}

	// Is UG toggle active?
	public boolean isUGActive() {
		scrollToElement(ugToggleActive);
		scrollToElement(ugToggleActive);
		try {
			return ugToggleActive.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Is PG toggle active?
	public boolean isPGActive() {
		scrollToElement(pgToggleActive);
		try {
			return pgToggleActive.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Is the bar graph canvas displayed?
	public boolean isBarGraphDisplayed() {
		scrollToElement(barChartCanvas);
		return barChartCanvas.isDisplayed();
	}

	// Are all checkboxes present and checked?
	public boolean areAllGraphFiltersChecked() {
		// There should be 4 checkboxes: All, Registered, Appeared, Qualified, and all
		// checked
		scrollToElement(selectYearsDropDown);
		return statFilterCheckboxes.size() == 4 && statFilterCheckboxes.stream().allMatch(WebElement::isSelected);
	}

	// Get label names for all checkboxes
	public List<String> getFilterLabels() {
		scrollToElement(selectYearsDropDown);
		return statCheckBoxLabels.stream().map(WebElement::getText).collect(Collectors.toList());
	}

	List<WebElement> loginButtons = Arrays.asList(rankPredictorButton, neetBoosterViewMoreButton,
			webinarHighlightViewMoreButton, statisticalAnalysisViewMoreButton);

	public boolean webPortalLogin(String expectedUrlSubstring) {

		List<WebElement> loginButtons = Arrays.asList(rankPredictorButton, neetBoosterViewMoreButton,
				webinarHighlightViewMoreButton, statisticalAnalysisViewMoreButton);

		for (WebElement loginButton : loginButtons) {
			scrollToElement(loginButton);
			boolean result = portalLogin.clickPlanBuyOrSignUpAndValidatePortal(loginButton, expectedUrlSubstring);
			if (!result) {
				return false; // If any one fails, return false immediately
			}
		}

		return true; // All buttons passed validation
	}

}
