package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class ProductDetailsElements {
    public ProductDetailsElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // Product Information
    @FindBy(css = "div.product-name h1")
    public WebElement productName;

    @FindBy(css = "div.product-price span")
    public WebElement productPrice;

    @FindBy(css = "div.short-description")
    public WebElement shortDescription;

    @FindBy(css = "div.full-description")
    public WebElement fullDescription;

    @FindBy(css = "div.product-sku")
    public WebElement productSku;

    // Product Attributes (Color, Size, etc.)
    @FindBy(css = "select#product_attribute_dropdown_1")
    public WebElement colorDropdown;

    @FindBy(css = "select#product_attribute_dropdown_2")
    public WebElement sizeDropdown;

    @FindBy(css = "ul.option-list li")
    public List<WebElement> colorOptions;

    @FindBy(css = "ul.option-list li")
    public List<WebElement> sizeOptions;

    // Quantity
    @FindBy(css = "input.qty-input")
    public WebElement quantityInput;

    @FindBy(css = "div.add-to-cart-panel")
    public WebElement addToCartPanel;

    // Action Buttons
    @FindBy(css = "button#add-to-cart-button-1")
    public WebElement addToCartButton;

    @FindBy(css = "button.add-to-wishlist-button")
    public WebElement addToWishlistButton;

    @FindBy(css = "button.add-to-compare-list-button")
    public WebElement addToCompareButton;

    @FindBy(css = "button.email-a-friend-button")
    public WebElement emailFriendButton;

    // Success/Error Messages
    @FindBy(css = "div.bar-notification")
    public WebElement notificationBar;

    @FindBy(css = "div.bar-notification p")
    public WebElement notificationMessage;

    @FindBy(css = "div.bar-notification a")
    public WebElement notificationLink;

    @FindBy(css = "span.close")
    public WebElement closeNotificationButton;

    // Stock Information
    @FindBy(css = "div.stock span")
    public WebElement stockAvailability;

    // Product Images
    @FindBy(css = "div.picture img")
    public WebElement mainProductImage;

    @FindBy(css = "div.picture-thumbs a")
    public List<WebElement> thumbnailImages;

    // Reviews
    @FindBy(css = "div.product-review-links a")
    public WebElement reviewLink;

    @FindBy(css = "div.product-review-overview div.rating")
    public WebElement productRating;

    // Related Products
    @FindBy(css = "div.related-products-grid div.item-box")
    public List<WebElement> relatedProducts;
}
