package core.tests;

import core.globals.Globals;
import core.pages.HomePage;
import core.utilities.BaseInformation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DEBUG TEST - Inspect Women Category Sorting and Wishlist
 */
public class DebugWomenSorting {
    
    @Test
    public void inspectWomenSorting() {
        WebDriver driver = BaseInformation.getDriver();
        HomePage homePage = new HomePage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING WOMEN SORTING & WISHLIST");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to home
        homePage.getUrl(Globals.baseUrl);
        homePage.acceptCookies();
        
        // Navigate to Women category
        System.out.println("\n📋 NAVIGATING TO WOMEN CATEGORY:");
        try {
            WebElement womenLink = driver.findElement(By.xpath("//a[@href='https://ecommerce.tealiumdemo.com/women.html']"));
            
            Actions actions = new Actions(driver);
            System.out.println("Hovering over WOMEN menu...");
            actions.moveToElement(womenLink).perform();
            Thread.sleep(1500);
            
            // Look for View All option
            try {
                WebElement viewAll = driver.findElement(By.xpath("//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'view all') and contains(@href, 'women')]"));
                System.out.println("Found 'View All' link, clicking...");
                viewAll.click();
            } catch (Exception e) {
                System.out.println("'View All' not found, clicking main WOMEN link...");
                womenLink.click();
            }
            
            Thread.sleep(3000);
            System.out.println("✓ Navigated to Women category");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
        } catch (Exception e) {
            System.out.println("Error navigating to Women: " + e.getMessage());
        }
        
        // Find Sort By dropdown
        System.out.println("\n📋 SORT BY DROPDOWN:");
        try {
            // Try multiple selectors
            System.out.println("Searching for sort/filter elements...");
            
            // Check all select elements
            List<WebElement> allSelects = driver.findElements(By.tagName("select"));
            System.out.println("Total <select> elements: " + allSelects.size());
            
            for (int i = 0; i < allSelects.size(); i++) {
                WebElement select = allSelects.get(i);
                String id = select.getAttribute("id");
                String name = select.getAttribute("name");
                String className = select.getAttribute("class");
                
                System.out.println((i + 1) + ". ID: '" + id + "' | Name: '" + name + "' | Class: '" + className + "'");
                
                // Get options
                List<WebElement> options = select.findElements(By.tagName("option"));
                System.out.println("   Options (" + options.size() + "):");
                for (WebElement option : options) {
                    String value = option.getAttribute("value");
                    String text = option.getText();
                    System.out.println("     - " + text + " | value: " + value);
                }
            }
            
            // Also check for toolbar with sort/filter options
            List<WebElement> toolbars = driver.findElements(By.xpath("//div[contains(@class,'toolbar')]"));
            System.out.println("\nToolbar elements found: " + toolbars.size());
            
        } catch (Exception e) {
            System.out.println("Error finding sort dropdown: " + e.getMessage());
        }
        
        // Select Price sorting
        System.out.println("\n📋 SELECTING PRICE SORT:");
        try {
            WebElement sortDropdown = driver.findElement(By.xpath("//select[contains(@class,'sorter') or contains(@id,'sorter')]"));
            
            // Find Price option
            List<WebElement> options = sortDropdown.findElements(By.tagName("option"));
            for (WebElement option : options) {
                String text = option.getText().toLowerCase();
                if (text.contains("price")) {
                    System.out.println("Found Price option: " + option.getText());
                    option.click();
                    Thread.sleep(3000);
                    System.out.println("✓ Price sorting selected");
                    System.out.println("Current URL: " + driver.getCurrentUrl());
                    break;
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error selecting price sort: " + e.getMessage());
        }
        
        // Check products and prices
        System.out.println("\n📋 PRODUCTS AND PRICES:");
        try {
            List<WebElement> products = driver.findElements(By.xpath("//ul[contains(@class,'products-grid')]//li[contains(@class,'item')]"));
            System.out.println("Total products: " + products.size());
            
            System.out.println("\nFirst 5 products with prices:");
            for (int i = 0; i < Math.min(5, products.size()); i++) {
                WebElement product = products.get(i);
                
                try {
                    WebElement nameElement = product.findElement(By.xpath(".//h2[@class='product-name']//a"));
                    String productName = nameElement.getText();
                    
                    WebElement priceElement = product.findElement(By.xpath(".//span[@class='price']"));
                    String price = priceElement.getText();
                    
                    System.out.println((i + 1) + ". " + productName + " - " + price);
                } catch (Exception ex) {
                    System.out.println((i + 1) + ". Error reading product details");
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error checking products: " + e.getMessage());
        }
        
        // Find Add to Wishlist buttons
        System.out.println("\n📋 WISHLIST BUTTONS:");
        try {
            List<WebElement> wishlistButtons = driver.findElements(By.xpath("//a[contains(@class,'link-wishlist') or contains(@title,'Add to Wishlist')]"));
            System.out.println("Wishlist buttons found: " + wishlistButtons.size());
            
            if (wishlistButtons.size() > 0) {
                System.out.println("\nFirst wishlist button:");
                WebElement firstButton = wishlistButtons.get(0);
                String className = firstButton.getAttribute("class");
                String title = firstButton.getAttribute("title");
                String href = firstButton.getAttribute("href");
                System.out.println("  Class: " + className);
                System.out.println("  Title: " + title);
                System.out.println("  Href: " + href);
            }
            
        } catch (Exception e) {
            System.out.println("Error finding wishlist buttons: " + e.getMessage());
        }
        
        // Check Account dropdown for wishlist count
        System.out.println("\n📋 ACCOUNT DROPDOWN - WISHLIST COUNT:");
        try {
            WebElement accountLink = driver.findElement(By.xpath("//a[contains(@class,'skip-account') or contains(@title,'Account')]"));
            System.out.println("Clicking ACCOUNT link...");
            accountLink.click();
            Thread.sleep(1500);
            
            // Find wishlist link
            List<WebElement> wishlistLinks = driver.findElements(By.xpath("//a[contains(@href,'wishlist') or contains(text(),'Wish List')]"));
            System.out.println("Wishlist links found: " + wishlistLinks.size());
            
            for (WebElement link : wishlistLinks) {
                String text = link.getText();
                String href = link.getAttribute("href");
                System.out.println("  - " + text + " | href: " + href);
            }
            
        } catch (Exception e) {
            System.out.println("Error checking account dropdown: " + e.getMessage());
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
