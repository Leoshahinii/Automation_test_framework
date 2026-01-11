package core.pages;

import core.elements.WishlistPageElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class WishlistPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    WishlistPageElements wishlistPageElements = new WishlistPageElements();

    public WishlistPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        BaseInformation.getDriver().get(url);
    }

    public String getPageTitle(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(wishlistPageElements.pageTitle)
                .getText();
    }

    /**
     * Kontrollon nëse wishlist është bosh
     */
    public boolean isWishlistEmpty(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(wishlistPageElements.emptyWishlistMessage)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Merr numrin e produkteve në wishlist
     */
    public int getWishlistItemCount(){
        try {
            basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(wishlistPageElements.wishlistItems.get(0));
            return wishlistPageElements.wishlistItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Merr emrin e produktit sipas indeksit
     */
    public String getProductNameByIndex(int index){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(wishlistPageElements.productNames.get(index))
                .getText();
    }

    /**
     * Merr çmimin e produktit sipas indeksit
     */
    public String getProductPriceByIndex(int index){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(wishlistPageElements.productPrices.get(index))
                .getText();
    }

    /**
     * Vendos sasinë për një produkt specifik
     */
    public void setQuantityByIndex(int index, int quantity){
        WebElement quantityInput = wishlistPageElements.quantityInputs.get(index);
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(quantityInput)
                .clear();
        quantityInput.sendKeys(String.valueOf(quantity));
    }

    /**
     * Shënjo checkbox për të shtuar në cart
     */
    public void selectAddToCartCheckboxByIndex(int index){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(wishlistPageElements.addToCartCheckboxes.get(index))
                .click();
    }

    /**
     * Shënjo të gjitha checkboxes për add to cart
     */
    public void selectAllAddToCartCheckboxes(){
        for(WebElement checkbox : wishlistPageElements.addToCartCheckboxes){
            if(!checkbox.isSelected()){
                basePageObject
                        .getWaitUtils()
                        .waitForElementClickable(checkbox)
                        .click();
            }
        }
    }

    /**
     * Kliko butonin Add to Cart
     */
    public void clickAddToCart(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(wishlistPageElements.addToCartButton)
                .click();
    }

    /**
     * Fshi një produkt nga wishlist
     */
    public void removeProductByIndex(int index){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(wishlistPageElements.removeButtons.get(index))
                .click();
    }

    /**
     * Fshi të gjitha produktet nga wishlist
     */
    public void removeAllProducts(){
        while(wishlistPageElements.removeButtons.size() > 0){
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(wishlistPageElements.removeButtons.get(0))
                    .click();
            
            // Prit që elementi të largohet
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Përditëso wishlist
     */
    public void clickUpdateWishlist(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(wishlistPageElements.updateWishlistButton)
                .click();
    }

    /**
     * Dërgo wishlist me email
     */
    public void clickEmailFriend(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(wishlistPageElements.emailFriendLink)
                .click();
    }

    /**
     * Kontrollon nëse një produkt specifik ekziston në wishlist
     */
    public boolean isProductInWishlist(String productName){
        for(WebElement product : wishlistPageElements.productNames){
            if(product.getText().contains(productName)){
                return true;
            }
        }
        return false;
    }

    /**
     * Flow i plotë: zgjedh produkt dhe shto në cart
     */
    public void addProductToCartByIndex(int index, int quantity){
        setQuantityByIndex(index, quantity);
        selectAddToCartCheckboxByIndex(index);
        clickAddToCart();
    }
}
