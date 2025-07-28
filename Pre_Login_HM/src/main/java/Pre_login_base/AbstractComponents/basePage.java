package Pre_login_base.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class basePage {
	protected WebDriver driver;
	protected WebDriverWait wait;

	// Constructor
	public basePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Wait for a WebElement directly (returns the same WebElement after visible)
	public WebElement waitForWebElementToAppear(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Wait for element using By (returns the WebElement)
	public WebElement waitForElementToAppear(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// Common method: Click element
	protected void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	// Type text into input field
	protected void enterText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

	// Read text from an element
	protected String getText(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).getText();
	}

	// Is element displayed
	protected boolean isElementVisible(WebElement element) {
		try {
			return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Get attribute value
	public String getAttribute(WebElement element, String attribute) {
		waitForWebElementToAppear(element);
		return element.getAttribute(attribute);
	}

	// Scroll to an element
	public void scrollToElement(WebElement element) {
		waitForWebElementToAppear(element);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}
	// Additional reusable actions as needed...

}
