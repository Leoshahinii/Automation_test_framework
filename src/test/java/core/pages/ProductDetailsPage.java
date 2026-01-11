package core.pages;

import core.elements.ProductDetailsElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ProductDetailsPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    ProductDetailsElements productDetailsElements = new ProductDetailsElements();

    public ProductDetailsPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        BaseInformation.getDriver().get(url);
    }

    public String getProductName(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(productDetailsElements.productName)
                .getText();
    }

    public String getProductPrice(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(productDetailsElements.productPrice)
                .getText();
    }

    public String getStockAvailability(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(productDetailsElements.stockAvailability)
                    .getText();
        } catch (Exception e) {
            return "In stock"; // Default if element not found
        }
    }

    /**
     * Zgjedh ngjyrën nga dropdown (nëse ekziston)
     */
    public void selectColor(String color){
        try {
            basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(productDetailsElements.colorDropdown);
            
            Select colorSelect = new Select(productDetailsElements.colorDropdown);
            colorSelect.selectByVisibleText(color);
        } catch (Exception e) {
            // Ngjyra nuk ekziston për këtë produkt
        }
    }

    /**
     * Zgjedh madhësinë nga dropdown (nëse ekziston)
     */
    public void selectSize(String size){
        try {
            basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(productDetailsElements.sizeDropdown);
            
            Select sizeSelect = new Select(productDetailsElements.sizeDropdown);
            sizeSelect.selectByVisibleText(size);
        } catch (Exception e) {
            // Madhësia nuk ekziston për këtë produkt
        }
    }

    /**
     * Vendos sasinë e produktit
     */
    public void setQuantity(int quantity){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(productDetailsElements.quantityInput)
                .clear();
        productDetailsElements.quantityInput.sendKeys(String.valueOf(quantity));
    }

    /**
     * Shto në shportë
     */
    public void clickAddToCart(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(productDetailsElements.addToCartButton)
                .click();
    }

    /**
     * Shto në wishlist
     */
    public void clickAddToWishlist(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(productDetailsElements.addToWishlistButton)
                .click();
    }

    /**
     * Shto në listën e krahasimit
     */
    public void clickAddToCompare(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(productDetailsElements.addToCompareButton)
                .click();
    }

    /**
     * Kontrollon nëse notifikimi u shfaq (sukses ose gabim)
     */
    public boolean isNotificationDisplayed(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(productDetailsElements.notificationBar)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Merr tekstin e notifikimit
     */
    public String getNotificationMessage(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(productDetailsElements.notificationMessage)
                    .getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Mbyll notifikimin
     */
    public void closeNotification(){
        try {
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(productDetailsElements.closeNotificationButton)
                    .click();
        } catch (Exception e) {
            // Butoni i mbylljes nuk ekziston
        }
    }

    /**
     * Flow i plotë: zgjedh color/size dhe shto në cart
     */
    public void addProductToCart(String color, String size, int quantity){
        if(color != null && !color.isEmpty()){
            selectColor(color);
        }
        if(size != null && !size.isEmpty()){
            selectSize(size);
        }
        setQuantity(quantity);
        clickAddToCart();
    }

    /**
     * Flow i plotë: zgjedh color/size dhe shto në wishlist
     */
    public void addProductToWishlist(String color, String size){
        if(color != null && !color.isEmpty()){
            selectColor(color);
        }
        if(size != null && !size.isEmpty()){
            selectSize(size);
        }
        clickAddToWishlist();
    }

    /**
     * Kliko në thumbnail image
     */
    public void clickThumbnailImage(int index){
        if(productDetailsElements.thumbnailImages.size() > index){
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(productDetailsElements.thumbnailImages.get(index))
                    .click();
        }
    }
}
