package core.pages;

import core.elements.HomePageElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    HomePageElements homePageElements = new HomePageElements();

    public HomePage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        System.out.println("════════════════════════════════════════");
        System.out.println("📍 NAVIGATING TO: " + url);
        System.out.println("════════════════════════════════════════");
        BaseInformation.getDriver().get(url);
    }

    public void acceptCookies(){
        try {
            // Wait for cookie popup to appear
            Thread.sleep(1500);
            
            System.out.println("✓ Accepting cookies...");
            // Click Opt-In radio button
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(homePageElements.cookieOptInRadio)
                    .click();
            
            System.out.println("✓ Opt-In selected, clicking SUBMIT...");
            // Click Submit button
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(homePageElements.cookieSubmitButton)
                    .click();
            
            System.out.println("✓ Cookies accepted and submitted");
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("⚠ Cookie popup not found or already dismissed");
        }
    }

    public void clickRegisterLink(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.registerLink)
                .click();
    }

    public void clickLoginLink(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.loginLink)
                .click();
    }

    public void clickWishlistLink(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.wishlistLink)
                .click();
    }

    public void clickShoppingCartLink(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.shoppingCartLink)
                .click();
    }

    public void searchForProduct(String productName){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(homePageElements.searchBox)
                .sendKeys(productName);
        
        homePageElements.searchButton.click();
    }

    public void navigateToApparelCategory(){
        // Tealium has Women category instead of Apparel
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.womenMenu)
                .click();
    }

    public void navigateToComputersCategory(){
        // Tealium has Men category
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.menMenu)
                .click();
    }

    public void navigateToElectronicsCategory(){
        // Tealium has Sale category
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(homePageElements.saleMenu)
                .click();
    }

    public boolean isUserLoggedIn(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(homePageElements.myAccountLink)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
