package core.pages;

import core.elements.CartPageElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CartPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    CartPageElements cartPageElements = new CartPageElements();

    public CartPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        BaseInformation.getDriver().get(url);
    }

    public String getPageTitle(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.pageTitle)
                .getText();
    }

    /**
     * Kontrollon nëse shporta është bosh
     */
    public boolean isCartEmpty(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.emptyCartMessage)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Merr numrin e produkteve në shportë
     */
    public int getCartItemCount(){
        try {
            basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.cartItems.get(0));
            return cartPageElements.cartItems.size();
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
                .waitForElementVisible(cartPageElements.productNames.get(index))
                .getText();
    }

    /**
     * Merr çmimin njësi të produktit sipas indeksit
     */
    public String getUnitPriceByIndex(int index){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.unitPrices.get(index))
                .getText();
    }

    /**
     * Merr subtotalin e produktit sipas indeksit
     */
    public String getSubtotalByIndex(int index){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.subtotals.get(index))
                .getText();
    }

    /**
     * Vendos sasinë për një produkt specifik
     */
    public void setQuantityByIndex(int index, int quantity){
        WebElement quantityInput = cartPageElements.quantityInputs.get(index);
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(quantityInput)
                .clear();
        quantityInput.sendKeys(String.valueOf(quantity));
    }

    /**
     * Përditëso shportën
     */
    public void clickUpdateCart(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(cartPageElements.updateCartButton)
                .click();
    }

    /**
     * Fshi një produkt nga shporta
     */
    public void removeProductByIndex(int index){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(cartPageElements.removeButtons.get(index))
                .click();
    }

    /**
     * Vazhdo blerjet
     */
    public void clickContinueShopping(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(cartPageElements.continueShoppingButton)
                .click();
    }

    /**
     * Apliko discount code
     */
    public void applyDiscountCode(String code){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.discountCodeInput)
                .sendKeys(code);
        
        cartPageElements.applyDiscountButton.click();
    }

    /**
     * Apliko gift card
     */
    public void applyGiftCard(String code){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.giftCardCodeInput)
                .sendKeys(code);
        
        cartPageElements.applyGiftCardButton.click();
    }

    /**
     * Merr order subtotal
     */
    public String getOrderSubtotal(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.orderSubtotal)
                .getText();
    }

    /**
     * Merr shipping cost
     */
    public String getShippingCost(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.shippingCost)
                    .getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    /**
     * Merr tax total
     */
    public String getTaxTotal(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.taxTotal)
                    .getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    /**
     * Merr order total
     */
    public String getOrderTotal(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.orderTotal)
                .getText();
    }

    /**
     * Estimate shipping
     */
    public void estimateShipping(String country, String state, String zipCode){
        // Select country
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(cartPageElements.countryDropdown);
        Select countrySelect = new Select(cartPageElements.countryDropdown);
        countrySelect.selectByVisibleText(country);

        // Select state if available
        if(state != null && !state.isEmpty()){
            try {
                basePageObject
                        .getWaitUtils()
                        .waitForElementVisible(cartPageElements.stateDropdown);
                Select stateSelect = new Select(cartPageElements.stateDropdown);
                stateSelect.selectByVisibleText(state);
            } catch (Exception e) {
                // State dropdown not available for this country
            }
        }

        // Enter zip code
        if(zipCode != null && !zipCode.isEmpty()){
            cartPageElements.zipCodeInput.sendKeys(zipCode);
        }

        // Click estimate button
        cartPageElements.estimateShippingButton.click();
    }

    /**
     * Prano terms of service
     */
    public void acceptTermsOfService(){
        if(!cartPageElements.termsOfServiceCheckbox.isSelected()){
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(cartPageElements.termsOfServiceCheckbox)
                    .click();
        }
    }

    /**
     * Kliko checkout
     */
    public void clickCheckout(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(cartPageElements.checkoutButton)
                .click();
    }

    /**
     * Flow i plotë: përditëso sasitë dhe vazhdo në checkout
     */
    public void proceedToCheckout(boolean acceptTerms){
        if(acceptTerms){
            acceptTermsOfService();
        }
        clickCheckout();
    }

    /**
     * Kontrollon nëse një produkt specifik ekziston në shportë
     */
    public boolean isProductInCart(String productName){
        for(WebElement product : cartPageElements.productNames){
            if(product.getText().contains(productName)){
                return true;
            }
        }
        return false;
    }

    /**
     * Merr mesazhin e gabimit (nëse ka)
     */
    public String getErrorMessage(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.errorMessage)
                    .getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Merr mesazhin e suksesit (nëse ka)
     */
    public String getSuccessMessage(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(cartPageElements.successMessage)
                    .getText();
        } catch (Exception e) {
            return "";
        }
    }
}
