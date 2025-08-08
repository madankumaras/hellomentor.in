package Pre_login.Pageobjects;

import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Pre_login_base.AbstractComponents.basePage;

public class Portal_LoginPage extends basePage {

	@FindBy(css = ".loginpage_login_number_container__qFCpn") // Main login block
	private WebElement loginBlock;

	@FindBy(css = ".loginpage_login_number_container__qFCpn svg") // The logo SVG under login block
	private WebElement logoSvg;

	@FindBy(css = ".custom-phone-input")
	private WebElement phoneInputField; // phone type='tel'

	@FindBy(id = "loginbtn")
	private WebElement loginButton;

	public Portal_LoginPage(WebDriver driver) {
		super(driver); // Call basePage constructor
		PageFactory.initElements(driver, this);
	}

	/**
	 * Clicks the given plan action button (UG/PG "Sign Up"/"Buy Now"), waits for
	 * new tab, validates portal URL, closes tab, returns true if ok.
	 */
	public boolean clickPlanBuyOrSignUpAndValidatePortal(WebElement btn, String expectedUrlSubstring) {
		String mainWindow = driver.getWindowHandle();
		Set<String> oldTabs = driver.getWindowHandles();

		btn.click(); // Click the button, which opens a new tab

		// Wait for new tab/tab handle changes
		String newTab = null;
		for (int i = 0; i < 15; i++) {
			Set<String> allTabs = driver.getWindowHandles();
			if (allTabs.size() > oldTabs.size()) {
				allTabs.removeAll(oldTabs);
				newTab = allTabs.iterator().next();
				break;
			}
			try {
				Thread.sleep(150);
			} catch (InterruptedException ignored) {
			}
		}
		if (newTab == null)
			throw new RuntimeException("No new tab was opened after clicking Buy Now / Sign Up!");

		driver.switchTo().window(newTab);
		boolean urlOk = driver.getCurrentUrl().contains(expectedUrlSubstring);
		
		isPortalLoginPage(); // Validate the portal login page elements

		driver.close();
		driver.switchTo().window(mainWindow);
		return urlOk;
	}

	// Validation: all elements present and displayed
	public boolean isPortalLoginPage() {
	    try {
	        boolean block = loginBlock.isDisplayed();
	        boolean logo = logoSvg.isDisplayed();
	        boolean phone = phoneInputField.isDisplayed();
	        boolean button = loginButton.isDisplayed();
	       // System.out.println("block: " + block + ", logo: " + logo + ", phone: " + phone + ", button: " + button);
	        return block && logo && phone && button;
	    } catch (NoSuchElementException e) {
	        System.out.println("Missing element: " + e.getMessage());
	        return false;
	    }
	}

}
