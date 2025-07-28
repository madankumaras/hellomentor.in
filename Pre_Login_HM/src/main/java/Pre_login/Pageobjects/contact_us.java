package Pre_login.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Pre_login_base.AbstractComponents.basePage;

public class contact_us extends basePage {

    // --- Header/Logo (optional, for logo presence check if needed) ---
    @FindBy(css = ".header_navbar_brand__syD_Y img[alt='logo']")
    private WebElement siteLogo;

    // --- Desktop Navigation: More > Contact Us (active link) ---
    @FindBy(css = "a.routesComponent_more__navlink_active__03R_9[href='/contact-us']")
    private WebElement desktopContactUsLink;

    // --- Desktop Navigation: 'More' dropdown (need to hover/click before clicking 'Contact Us') ---
    @FindBy(css = ".routesComponent_navbar_active_navlink__AQOZi")
    private WebElement moreDropdown;

    // --- Mobile Navigation: 'Contact Us' ---
    @FindBy(xpath = "//p[text()='Contact Us']")
    private WebElement mobileContactUsLink;

    // --- Mobile 'More' or Hamburger Menu icon ---
    @FindBy(css = ".header_mobile_menu__tgRYy")
    private WebElement mobileMenuIcon;

    // --- Constructor ---
    public contact_us(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // --- Page Actions ---

    // From desktop, open 'More' dropdown and click 'Contact Us'
    public void openDesktopContactUs() {
        moreDropdown.click();
        desktopContactUsLink.click();
    }

    // From mobile, open hamburger and click 'Contact Us'
    public void openMobileContactUs() {
        mobileMenuIcon.click();
        mobileContactUsLink.click();
    }

    public boolean isLogoDisplayed() {
        return siteLogo.isDisplayed();
    }

    // You can add form fill/submit methods if Contact Us page has a form!
}
