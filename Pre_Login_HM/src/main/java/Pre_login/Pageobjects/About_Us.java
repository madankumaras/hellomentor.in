package Pre_login.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Pre_login_base.AbstractComponents.basePage;

public class About_Us extends basePage {

    @FindBy(css = "nav .routesComponent_navbar_active_navlink__AQOZi")
    private WebElement aboutUsMenuLink;

    @FindBy(css = ".header_navbar_brand__syD_Y img[alt='logo']")
    private WebElement siteLogo;

    @FindBy(id = "header-search-input")
    private WebElement headerSearchInput;

    @FindBy(id = "header-login")
    private WebElement loginButton;

    @FindBy(css = ".header_mobile_loginbtn__46zyB")
    private WebElement mobileLoginButton;

    @FindBy(css = ".header_mobile_menu__tgRYy")
    private WebElement mobileMenuButton;

    // Attend a FREE 1-to-1 Counselling Session.
    @FindBy(xpath = "//button[normalize-space()='Book Now']")
    private WebElement submitButton;

    // Privacy Policy link
    @FindBy(xpath = "//a[normalize-space()='Privacy Policy']")
    private WebElement privacyPolicyLink;

    // Referral Policy link
    @FindBy(xpath = "//a[normalize-space()='Referral Policy']")
    private WebElement referralPolicyLink;

    // Terms of Services link
    @FindBy(xpath = "//a[normalize-space()='Terms of Services']")
    private WebElement termsOfServicesLink;

    // Cancellation Policy link
    @FindBy(xpath = "//a[normalize-space()='Cancellation Policy']")
    private WebElement cancellationPolicyLink;

    // FAQ link
    @FindBy(xpath = "//a[normalize-space()='FAQ']")
    private WebElement faqLink;

    // Constructor
    public About_Us(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAboutUsMenuLink() {
        aboutUsMenuLink.click();
    }

    public boolean isLogoDisplayed() {
        return siteLogo.isDisplayed();
    }

    public void searchFromHeader(String query) {
        headerSearchInput.clear();
        headerSearchInput.sendKeys(query);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void clickMobileLoginButton() {
        mobileLoginButton.click();
    }

    public void clickMobileMenuButton() {
        mobileMenuButton.click();
    }

    public void clickBookNow() {
        submitButton.click();
        
    }

    public void clickPrivacyPolicy() {
        privacyPolicyLink.click();
    }

    public void clickReferralPolicy() {
      
        referralPolicyLink.click();
    }

    public void clickTermsOfServices() {
     
        termsOfServicesLink.click();
    }

    public void clickCancellationPolicy() {
        
        cancellationPolicyLink.click();
    }

    public void clickFAQ() {
        
      faqLink.click();
    }

    // The rest of your BasePage utilities like scrollToElement(WebElement) and waitForVisibility(WebElement) 
    // can be used as you already designed them.

}
