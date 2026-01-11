package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
import core.pages.HomePage;
import core.utilities.BaseInformation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DEBUG TEST - Inspect Wishlist and Shopping Cart
 */
public class DebugWishlistCart {
    
    @Test
    public void inspectWishlistCart() {
        WebDriver driver = BaseInformation.getDriver();
        HomePage homePage = new HomePage();
        AccountLoginPage loginPage = new AccountLoginPage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING WISHLIST & CART");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to home and login
        homePage.getUrl(Globals.baseUrl);
        homePage.acceptCookies();
        
        // Login
        loginPage.clickLoginLink();
        loginPage.setEmail("leoshahini3@gmail.com");
        loginPage.setPassword("test123");
        loginPage.clickLoginButton();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to wishlist
        System.out.println("\n📋 NAVIGATING TO WISHLIST:");
        try {
            driver.get("https://ecommerce.tealiumdemo.com/wishlist/");
            Thread.sleep(3000);
            
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
            // Find wishlist table
            List<WebElement> wishlistItems = driver.findElements(By.xpath("//table[@id='wishlist-table']//tr[contains(@class,'item')]"));
            System.out.println("Wishlist items found: " + wishlistItems.size());
            
            if (wishlistItems.size() > 0) {
                System.out.println("\nFirst wishlist item:");
                WebElement firstItem = wishlistItems.get(0);
                
                // Product name
                try {
                    WebElement productName = firstItem.findElement(By.xpath(".//h3[@class='product-name']//a"));
                    System.out.println("  Product: " + productName.getText());
                } catch (Exception e) {
                    System.out.println("  Product name not found");
                }
                
                // Price
                try {
                    WebElement price = firstItem.findElement(By.xpath(".//span[@class='price']"));
                    System.out.println("  Price: " + price.getText());
                } catch (Exception e) {
                    System.out.println("  Price not found");
                }
                
                // Add to Cart button
                try {
                    List<WebElement> addToCartBtns = firstItem.findElements(By.xpath(".//button[contains(@title,'Add to Cart') or contains(@class,'btn-cart')]"));
                    System.out.println("  Add to Cart buttons: " + addToCartBtns.size());
                    
                    if (addToCartBtns.size() > 0) {
                        WebElement btn = addToCartBtns.get(0);
                        System.out.println("    Button class: " + btn.getAttribute("class"));
                        System.out.println("    Button title: " + btn.getAttribute("title"));
                        System.out.println("    Button text: " + btn.getText());
                    }
                } catch (Exception e) {
                    System.out.println("  Add to Cart button not found: " + e.getMessage());
                }
                
                // Check for color/size options
                try {
                    List<WebElement> colorOptions = firstItem.findElements(By.xpath(".//ul[contains(@class,'configurable-swatch-list')]//li"));
                    System.out.println("  Color swatches: " + colorOptions.size());
                    
                    if (colorOptions.size() > 0) {
                        for (int i = 0; i < Math.min(3, colorOptions.size()); i++) {
                            WebElement color = colorOptions.get(i);
                            String className = color.getAttribute("class");
                            System.out.println("    Color " + (i + 1) + ": " + className);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("  Color options not found");
                }
                
                try {
                    List<WebElement> sizeOptions = firstItem.findElements(By.xpath(".//select[contains(@name,'size') or contains(@name,'super_attribute')]"));
                    System.out.println("  Size dropdowns: " + sizeOptions.size());
                    
                    if (sizeOptions.size() > 0) {
                        WebElement sizeDropdown = sizeOptions.get(0);
                        List<WebElement> options = sizeDropdown.findElements(By.tagName("option"));
                        System.out.println("    Size options:");
                        for (WebElement option : options) {
                            System.out.println("      - " + option.getText());
                        }
                    }
                } catch (Exception e) {
                    System.out.println("  Size dropdown not found");
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error navigating to wishlist: " + e.getMessage());
        }
        
        // Check shopping cart link
        System.out.println("\n📋 SHOPPING CART LINK:");
        try {
            List<WebElement> cartLinks = driver.findElements(By.xpath("//a[contains(@href,'checkout/cart') or contains(@class,'cart')]"));
            System.out.println("Cart links found: " + cartLinks.size());
            
            for (int i = 0; i < Math.min(3, cartLinks.size()); i++) {
                WebElement link = cartLinks.get(i);
                String href = link.getAttribute("href");
                String className = link.getAttribute("class");
                String text = link.getText();
                System.out.println((i + 1) + ". Text: '" + text + "' | Class: " + className + " | Href: " + href);
            }
            
        } catch (Exception e) {
            System.out.println("Error finding cart links: " + e.getMessage());
        }
        
        // Navigate to cart page
        System.out.println("\n📋 CART PAGE STRUCTURE:");
        try {
            driver.get("https://ecommerce.tealiumdemo.com/checkout/cart/");
            Thread.sleep(3000);
            
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
            // Find cart items
            List<WebElement> cartItems = driver.findElements(By.xpath("//table[@id='shopping-cart-table']//tr[contains(@class,'item-')]"));
            System.out.println("Cart items: " + cartItems.size());
            
            // Check for quantity field
            List<WebElement> qtyFields = driver.findElements(By.xpath("//input[contains(@name,'cart') and contains(@name,'qty')]"));
            System.out.println("Quantity fields: " + qtyFields.size());
            
            if (qtyFields.size() > 0) {
                WebElement qtyField = qtyFields.get(0);
                System.out.println("  First qty field:");
                System.out.println("    Name: " + qtyField.getAttribute("name"));
                System.out.println("    Value: " + qtyField.getAttribute("value"));
                System.out.println("    Class: " + qtyField.getAttribute("class"));
            }
            
            // Check for Update button
            List<WebElement> updateBtns = driver.findElements(By.xpath("//button[contains(@title,'Update') or contains(text(),'Update')]"));
            System.out.println("Update buttons: " + updateBtns.size());
            
            // Check for price columns
            List<WebElement> priceCells = driver.findElements(By.xpath("//table[@id='shopping-cart-table']//td[contains(@class,'price')]"));
            System.out.println("Price cells: " + priceCells.size());
            
            // Check for Grand Total
            List<WebElement> grandTotalElements = driver.findElements(By.xpath("//tr[contains(@class,'grand_total')]//span[@class='price']"));
            System.out.println("Grand Total elements: " + grandTotalElements.size());
            
            if (grandTotalElements.size() > 0) {
                System.out.println("  Grand Total: " + grandTotalElements.get(0).getText());
            }
            
        } catch (Exception e) {
            System.out.println("Error checking cart: " + e.getMessage());
        }
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ INSPECTION COMPLETE");
        System.out.println("════════════════════════════════════════");
        
        System.out.println("\n⏳ Browser will stay open for 10 seconds...");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @AfterTest
    public void cleanup() {
        BaseInformation.quit();
    }
}
