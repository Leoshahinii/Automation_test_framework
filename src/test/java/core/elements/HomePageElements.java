package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageElements {
    public HomePageElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // ★★★ TEALIUM E-COMMERCE LOCATORS ★★★
    // Header Navigation
    // Tealium doesn't have direct Register link - must click ACCOUNT first
    @FindBy(xpath = "//a[contains(text(),'ACCOUNT') or contains(@class,'skip-account')]")
    public WebElement accountLink;
    
    @FindBy(xpath = "//a[contains(text(),'Create an Account') or contains(text(),'Register')]")
    public WebElement registerLink;

    @FindBy(xpath = "//a[contains(text(),'Sign In') or contains(text(),'Log In') or contains(text(),'Login') or contains(@href,'login')]")
    public WebElement loginLink;

    @FindBy(xpath = "//a[contains(text(),'Account') or contains(text(),'My Account') or contains(@href,'account')]")
    public WebElement myAccountLink;

    @FindBy(xpath = "//a[contains(text(),'Wishlist') or contains(@href,'wishlist')]")
    public WebElement wishlistLink;

    @FindBy(xpath = "//a[contains(text(),'Cart') or contains(@href,'cart') or contains(@class,'cart')]")
    public WebElement shoppingCartLink;

    // Search
    @FindBy(css = "input[type='search'], input[name='q'], input[placeholder*='Search']")
    public WebElement searchBox;

    @FindBy(css = "button[type='submit'], button.search-button")
    public WebElement searchButton;

    // Main Menu Categories - TEALIUM (Women, Men, Sale)
    @FindBy(xpath = "//a[contains(text(),'Women') or contains(text(),'WOMEN')]")
    public WebElement womenMenu;

    @FindBy(xpath = "//a[contains(text(),'Men') or contains(text(),'MEN')]")
    public WebElement menMenu;

    @FindBy(xpath = "//a[contains(text(),'Sale') or contains(text(),'SALE')]")
    public WebElement saleMenu;

    @FindBy(xpath = "//a[contains(text(),'Accessories') or contains(text(),'ACCESSORIES')]")
    public WebElement accessoriesMenu;

    // Cookie Consent Popup
    @FindBy(css = "input[id='privacy_pref_optin']")
    public WebElement cookieOptInRadio;

    @FindBy(xpath = "//div[contains(@class,'privacy_prompt')]//button[contains(text(),'SUBMIT')]")
    public WebElement cookieSubmitButton;

    @FindBy(xpath = "//ul[@class='top-menu']//a[contains(text(),'Jewelry')]")
    public WebElement jewelryMenu;

    @FindBy(xpath = "//ul[@class='top-menu']//a[contains(text(),'Gift Cards')]")
    public WebElement giftCardsMenu;

    // Featured Products
    @FindBy(css = "div.product-grid div.item-box")
    public WebElement featuredProducts;

    // Footer Links
    @FindBy(css = "a[href='/contactus']")
    public WebElement contactUsLink;

}
