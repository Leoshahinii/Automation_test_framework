package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPageElements {
    public CartPageElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // Page Header
    @FindBy(css = "div.page-title h1")
    public WebElement pageTitle;

    // Cart Items
    @FindBy(css = "div.order-summary-content")
    public WebElement cartContent;

    @FindBy(css = "tbody tr.cart-item-row")
    public List<WebElement> cartItems;

    // Product Details in Cart
    @FindBy(css = "td.product a.product-name")
    public List<WebElement> productNames;

    @FindBy(css = "td.product div.attributes")
    public List<WebElement> productAttributes;

    @FindBy(css = "td.unit-price span")
    public List<WebElement> unitPrices;

    @FindBy(css = "td.quantity input.qty-input")
    public List<WebElement> quantityInputs;

    @FindBy(css = "td.subtotal span")
    public List<WebElement> subtotals;

    // Remove Buttons
    @FindBy(css = "button.remove-btn")
    public List<WebElement> removeButtons;

    // Update Cart
    @FindBy(css = "button[name='updatecart']")
    public WebElement updateCartButton;

    @FindBy(css = "button[name='continueshopping']")
    public WebElement continueShoppingButton;

    // Discount/Coupon
    @FindBy(css = "input.discount-coupon-code")
    public WebElement discountCodeInput;

    @FindBy(css = "button.apply-discount-coupon-code")
    public WebElement applyDiscountButton;

    @FindBy(css = "input.gift-card-coupon-code")
    public WebElement giftCardCodeInput;

    @FindBy(css = "button.apply-gift-card-coupon-code")
    public WebElement applyGiftCardButton;

    // Order Totals
    @FindBy(css = "tr.order-subtotal span.value-summary")
    public WebElement orderSubtotal;

    @FindBy(css = "tr.shipping-cost span.value-summary")
    public WebElement shippingCost;

    @FindBy(css = "tr.tax-value span.value-summary")
    public WebElement taxTotal;

    @FindBy(css = "tr.order-total span.value-summary")
    public WebElement orderTotal;

    @FindBy(css = "tr.discount span.value-summary")
    public WebElement discountAmount;

    // Estimate Shipping
    @FindBy(css = "select#CountryId")
    public WebElement countryDropdown;

    @FindBy(css = "select#StateProvinceId")
    public WebElement stateDropdown;

    @FindBy(css = "input#ZipPostalCode")
    public WebElement zipCodeInput;

    @FindBy(css = "button.estimate-shipping-button")
    public WebElement estimateShippingButton;

    // Checkout
    @FindBy(css = "button#checkout")
    public WebElement checkoutButton;

    @FindBy(css = "input#termsofservice")
    public WebElement termsOfServiceCheckbox;

    // Empty Cart Message
    @FindBy(css = "div.no-data")
    public WebElement emptyCartMessage;

    // Messages
    @FindBy(css = "div.message-error")
    public WebElement errorMessage;

    @FindBy(css = "div.message-success")
    public WebElement successMessage;
}
