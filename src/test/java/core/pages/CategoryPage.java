package core.pages;

import core.elements.CategoryPageElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class CategoryPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    CategoryPageElements categoryPageElements = new CategoryPageElements();

    public CategoryPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        BaseInformation.getDriver().get(url);
    }

    public String getCategoryTitle(){
        return basePageObject
                .getWaitUtils()
                .waitForElementVisible(categoryPageElements.categoryTitle)
                .getText();
    }

    public int getProductCount(){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(categoryPageElements.productItems.get(0));
        return categoryPageElements.productItems.size();
    }

    public void clickProductByIndex(int index){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(categoryPageElements.productTitles.get(index))
                .click();
    }

    public void clickProductByName(String productName){
        for(WebElement product : categoryPageElements.productTitles){
            if(product.getText().contains(productName)){
                basePageObject
                        .getWaitUtils()
                        .waitForElementClickable(product)
                        .click();
                break;
            }
        }
    }

    public void sortByOption(String option){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(categoryPageElements.sortByDropdown);
        
        Select sortBy = new Select(categoryPageElements.sortByDropdown);
        sortBy.selectByVisibleText(option);
    }

    public void setDisplayPerPage(String number){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(categoryPageElements.displayPerPageDropdown);
        
        Select displayPerPage = new Select(categoryPageElements.displayPerPageDropdown);
        displayPerPage.selectByVisibleText(number);
    }

    public void addProductToCartByIndex(int index){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(categoryPageElements.addToCartButtons.get(index))
                .click();
    }

    public void clickNextPage(){
        if(isElementPresent(categoryPageElements.nextPageButton)){
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(categoryPageElements.nextPageButton)
                    .click();
        }
    }

    public void clickPreviousPage(){
        if(isElementPresent(categoryPageElements.previousPageButton)){
            basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(categoryPageElements.previousPageButton)
                    .click();
        }
    }

    public void selectSubCategory(String subCategoryName){
        for(WebElement subCategory : categoryPageElements.subCategoryTitles){
            if(subCategory.getText().contains(subCategoryName)){
                basePageObject
                        .getWaitUtils()
                        .waitForElementClickable(subCategory)
                        .click();
                break;
            }
        }
    }

    public List<WebElement> getAllProducts(){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(categoryPageElements.productItems.get(0));
        return categoryPageElements.productItems;
    }

    public boolean hasProducts(){
        try {
            return categoryPageElements.productItems.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isElementPresent(WebElement element){
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
