package core.tests;

import core.utilities.BaseInformation;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class DebugCartAfterWishlist extends BaseInformation {

    @Test
    public void debugCartFlow() throws InterruptedException {
        System.out.println("════════════════════════════════════════");
        System.out.println("DEBUG: CART FLOW FROM WISHLIST");
        System.out.println("════════════════════════════════════════");
        
        WebDriver driver = getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Sign in
        System.out.println("\n===== SIGNING IN =====");
        driver.get("https://ecommerce.tealiumdemo.com/");
        Thread.sleep(2000);
        
        // Accept cookies
        try {
            WebElement optInRadio = driver.findElement(By.id("notice-cookie-optin"));
            optInRadio.click();
            Thread.sleep(500);
            WebElement submitButton = driver.findElement(By.xpath("//button[contains(@class,'submit')]"));
            submitButton.click();
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Cookie popup not found");
        }
        
        // Click Account
        WebElement accountLink = driver.findElement(By.xpath("//a[@title='Account']"));
        accountLink.click();
        Thread.sleep(1000);
        
        // Click Log In
        WebElement loginLink = driver.findElement(By.xpath("//a[@title='Log In']"));
        loginLink.click();
        Thread.sleep(2000);
        
        // Enter credentials
        driver.findElement(By.id("email")).sendKeys("leoshahini3@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("test123");
        driver.findElement(By.id("send2")).click();
        Thread.sleep(3000);
        
        System.out.println("✓ Signed in");
        
        // Go to women category and add a product to wishlist
        System.out.println("\n===== ADDING 1 PRODUCT TO WISHLIST =====");
        driver.get("https://ecommerce.tealiumdemo.com/women.html");
        Thread.sleep(2000);
        
        List<WebElement> products = driver.findElements(By.xpath("//li[contains(@class,'item')]"));
        System.out.println("Found " + products.size() + " products");
        
        if (products.size() > 0) {
            WebElement firstProduct = products.get(0);
            WebElement wishlistBtn = firstProduct.findElement(By.xpath(".//a[contains(@class,'link-wishlist')]"));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", wishlistBtn);
            Thread.sleep(500);
            js.executeScript("arguments[0].click();", wishlistBtn);
            Thread.sleep(3000);
            System.out.println("✓ Product added to wishlist");
        }
        
        // Go to wishlist
        System.out.println("\n===== CHECKING WISHLIST =====");
        driver.get("https://ecommerce.tealiumdemo.com/wishlist/");
        Thread.sleep(2000);
        
        List<WebElement> wishlistItems = driver.findElements(
            By.xpath("//form[@id='wishlist-view-form']//tbody//tr"));
        System.out.println("Wishlist items: " + wishlistItems.size());
        
        if (wishlistItems.size() > 0) {
            System.out.println("\n===== ADDING TO CART FROM WISHLIST =====");
            WebElement item = wishlistItems.get(0);
            
            // Check for color selection
            List<WebElement> colorOptions = item.findElements(
                By.xpath(".//ul[contains(@class,'configurable-swatch-list')]//li//a"));
            System.out.println("Color options: " + colorOptions.size());
            
            // Check for size selection
            List<WebElement> sizeDropdowns = item.findElements(
                By.xpath(".//select[contains(@name,'super_attribute')]"));
            System.out.println("Size dropdowns: " + sizeDropdowns.size());
            
            // If color options exist, select first one
            if (colorOptions.size() > 0) {
                System.out.println("Selecting color...");
                js.executeScript("arguments[0].click();", colorOptions.get(0));
                Thread.sleep(1500);
            }
            
            // If size dropdown exists, select a size
            if (sizeDropdowns.size() > 0) {
                System.out.println("Selecting size...");
                Select select = new Select(sizeDropdowns.get(0));
                List<WebElement> options = select.getOptions();
                System.out.println("Size options: " + options.size());
                for (WebElement option : options) {
                    System.out.println("  - " + option.getText());
                }
                if (options.size() > 1) {
                    select.selectByIndex(1);
                    Thread.sleep(1500);
                    System.out.println("Selected size: " + select.getFirstSelectedOption().getText());
                }
            }
            
            // Find and click Add to Cart
            List<WebElement> addToCartBtns = item.findElements(
                By.xpath(".//button[contains(@title,'Add to Cart')]"));
            System.out.println("Add to Cart buttons: " + addToCartBtns.size());
            
            if (addToCartBtns.size() > 0) {
                WebElement addBtn = addToCartBtns.get(0);
                System.out.println("Button text: " + addBtn.getText());
                System.out.println("Button enabled: " + addBtn.isEnabled());
                
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addBtn);
                Thread.sleep(500);
                js.executeScript("arguments[0].click();", addBtn);
                System.out.println("Clicked Add to Cart button");
                Thread.sleep(5000); // Wait longer to see what happens
                
                // Check for success message or errors
                try {
                    List<WebElement> successMsgs = driver.findElements(
                        By.xpath("//li[contains(@class,'success-msg')]"));
                    System.out.println("Success messages: " + successMsgs.size());
                    for (WebElement msg : successMsgs) {
                        System.out.println("  - " + msg.getText());
                    }
                } catch (Exception e) {
                    System.out.println("No success messages found");
                }
                
                try {
                    List<WebElement> errorMsgs = driver.findElements(
                        By.xpath("//li[contains(@class,'error-msg')]"));
                    System.out.println("Error messages: " + errorMsgs.size());
                    for (WebElement msg : errorMsgs) {
                        System.out.println("  - " + msg.getText());
                    }
                } catch (Exception e) {
                    System.out.println("No error messages found");
                }
                
                System.out.println("Current URL: " + driver.getCurrentUrl());
            }
        }
        
        // Check cart
        System.out.println("\n===== CHECKING CART =====");
        driver.get("https://ecommerce.tealiumdemo.com/checkout/cart/");
        Thread.sleep(3000);
        
        // Check cart mini display in header
        try {
            WebElement cartCount = driver.findElement(By.xpath("//span[@class='count']"));
            System.out.println("Cart count in header: " + cartCount.getText());
        } catch (Exception e) {
            System.out.println("Cart count not found in header");
        }
        
        // Check for empty cart message
        String bodyText = driver.findElement(By.tagName("body")).getText();
        if (bodyText.contains("You have no items in your shopping cart")) {
            System.out.println("✗ Cart is EMPTY");
        } else {
            System.out.println("✓ Cart has items");
        }
        
        // Check cart table
        List<WebElement> cartItems = driver.findElements(
            By.xpath("//table[@id='shopping-cart-table']//tbody//tr"));
        System.out.println("Cart table rows: " + cartItems.size());
        
        for (int i = 0; i < cartItems.size(); i++) {
            WebElement row = cartItems.get(i);
            System.out.println("  Row " + i + " class: " + row.getAttribute("class"));
        }
        
        System.out.println("\nTest completed");
    }
}
