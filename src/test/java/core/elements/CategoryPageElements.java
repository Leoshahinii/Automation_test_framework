package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CategoryPageElements {
    public CategoryPageElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // Category Header
    @FindBy(css = "div.page-title h1")
    public WebElement categoryTitle;

    // Product Grid
    @FindBy(css = "div.product-grid div.item-box")
    public List<WebElement> productItems;

    @FindBy(css = "div.item-box h2.product-title a")
    public List<WebElement> productTitles;

    @FindBy(css = "div.item-box span.price")
    public List<WebElement> productPrices;

    @FindBy(css = "button.product-box-add-to-cart-button")
    public List<WebElement> addToCartButtons;

    // Sorting and Filtering
    @FindBy(css = "select#products-orderby")
    public WebElement sortByDropdown;

    @FindBy(css = "select#products-pagesize")
    public WebElement displayPerPageDropdown;

    @FindBy(css = "select#products-viewmode")
    public WebElement viewModeDropdown;

    // Filter Options
    @FindBy(css = "div.filter-block")
    public WebElement filterBlock;

    @FindBy(xpath = "//div[@class='filter-block']//label")
    public List<WebElement> filterOptions;

    // Pagination
    @FindBy(css = "div.pager")
    public WebElement pagerSection;

    @FindBy(css = "a.next-page")
    public WebElement nextPageButton;

    @FindBy(css = "a.previous-page")
    public WebElement previousPageButton;

    @FindBy(css = "li.current-page")
    public WebElement currentPageNumber;

    // Sub-categories (for categories like Apparel -> Shoes, Clothing, Accessories)
    @FindBy(css = "div.sub-category-grid div.item-box")
    public List<WebElement> subCategories;

    @FindBy(css = "div.sub-category-item h2.title a")
    public List<WebElement> subCategoryTitles;

    // No products message
    @FindBy(css = "div.no-result")
    public WebElement noProductsMessage;
}
