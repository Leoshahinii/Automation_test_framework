package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class WishlistPageElements {
    public WishlistPageElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // Page Header
    @FindBy(css = "div.page-title h1")
    public WebElement pageTitle;

    // Wishlist Items
    @FindBy(css = "div.wishlist-content")
    public WebElement wishlistContent;

    @FindBy(css = "tbody tr.cart-item-row")
    public List<WebElement> wishlistItems;

    // Product Details in Wishlist
    @FindBy(css = "td.product a.product-name")
    public List<WebElement> productNames;

    @FindBy(css = "td.unit-price span")
    public List<WebElement> productPrices;

    @FindBy(css = "td.quantity input.qty-input")
    public List<WebElement> quantityInputs;

    @FindBy(css = "td.subtotal span")
    public List<WebElement> subtotals;

    // Checkboxes
    @FindBy(css = "input[name='addtocart']")
    public List<WebElement> addToCartCheckboxes;

    // Remove Buttons
    @FindBy(css = "button.remove-btn")
    public List<WebElement> removeButtons;

    // Action Buttons
    @FindBy(css = "button[name='updatecart']")
    public WebElement updateWishlistButton;

    @FindBy(css = "button[name='addtocartbutton']")
    public WebElement addToCartButton;

    @FindBy(css = "a.email-a-friend")
    public WebElement emailFriendLink;

    // Empty Wishlist Message
    @FindBy(css = "div.no-data")
    public WebElement emptyWishlistMessage;

    // URL for Sharing
    @FindBy(css = "a.share-link")
    public WebElement shareWishlistLink;

    @FindBy(css = "input.wishlist-url")
    public WebElement wishlistUrlInput;
}
