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
 * DEBUG TEST - Inspect Men Category Filters
 */
public class DebugMenFilters {
    
    @Test
    public void inspectMenFilters() {
        WebDriver driver = BaseInformation.getDriver();
        HomePage homePage = new HomePage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING MEN CATEGORY & FILTERS");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to home
        homePage.getUrl(Globals.baseUrl);
        homePage.acceptCookies();
        
        // Navigate to Men category
        System.out.println("\n📋 NAVIGATING TO MEN CATEGORY:");
        try {
            WebElement menLink = driver.findElement(By.xpath("//a[@href='https://ecommerce.tealiumdemo.com/men.html']"));
            
            Actions actions = new Actions(driver);
            System.out.println("Hovering over MEN menu...");
            actions.moveToElement(menLink).perform();
            Thread.sleep(1500);
            
            // Click Men or View All
            menLink.click();
            Thread.sleep(3000);
            System.out.println("✓ Navigated to Men category");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
        } catch (Exception e) {
            System.out.println("Error navigating to Men: " + e.getMessage());
        }
        
        // Find Shopping Options panel
        System.out.println("\n📋 SHOPPING OPTIONS PANEL:");
        try {
            List<WebElement> panels = driver.findElements(By.xpath("//div[contains(@class,'block-layered-nav')]"));
            System.out.println("Layered nav blocks found: " + panels.size());
            
            // Find all filter categories
            List<WebElement> filterTitles = driver.findElements(By.xpath("//div[contains(@class,'block-layered-nav')]//dt"));
            System.out.println("\nFilter categories:");
            for (WebElement title : filterTitles) {
                System.out.println("  - " + title.getText());
            }
            
        } catch (Exception e) {
            System.out.println("Error finding shopping options: " + e.getMessage());
        }
        
        // Find Color filter
        System.out.println("\n📋 COLOR FILTER OPTIONS:");
        try {
            List<WebElement> colorOptions = driver.findElements(By.xpath("//dt[contains(text(),'Color')]/following-sibling::dd[1]//a"));
            System.out.println("Color options found: " + colorOptions.size());
            
            for (int i = 0; i < colorOptions.size(); i++) {
                WebElement color = colorOptions.get(i);
                String colorName = color.getText().trim();
                String href = color.getAttribute("href");
                String className = color.getAttribute("class");
                String title = color.getAttribute("title");
                
                // Check if this is a swatch with image - look for background or img
                try {
                    WebElement img = color.findElement(By.xpath(".//img"));
                    String imgSrc = img.getAttribute("src");
                    System.out.println((i+1) + ". Text: '" + colorName + "' | Title: '" + title + "' | Class: " + className);
                    System.out.println("   Image src: " + imgSrc);
                } catch (Exception ex) {
                    System.out.println((i+1) + ". Text: '" + colorName + "' | Title: '" + title + "' | Class: " + className);
                }
            }
            
            // Click on black color - check multiple ways
            System.out.println("\n📋 FINDING BLACK COLOR:");
            WebElement blackColor = null;
            
            // Try by href parameter (color=16 usually represents black)
            try {
                blackColor = driver.findElement(By.xpath("//dt[contains(text(),'Color')]/following-sibling::dd[1]//a[@href='https://ecommerce.tealiumdemo.com/men.html?color=16']"));
                System.out.println("Found black color by href (color=16)");
            } catch (Exception ex) {
                System.out.println("Black not found by color=16, trying other IDs...");
                
                // Try different color IDs that might represent black
                String[] possibleBlackIds = {"16", "20", "22", "17"};
                for (String id : possibleBlackIds) {
                    try {
                        blackColor = driver.findElement(By.xpath("//dt[contains(text(),'Color')]/following-sibling::dd[1]//a[contains(@href,'color=" + id + "')]"));
                        System.out.println("Trying color=" + id + ", text: " + blackColor.getText());
                        break;
                    } catch (Exception e2) {
                        // continue
                    }
                }
            }
            
            if (blackColor != null) {
                System.out.println("Clicking black color...");
                blackColor.click();
                Thread.sleep(3000);
                System.out.println("✓ Black color filter applied");
                System.out.println("Current URL: " + driver.getCurrentUrl());
            } else {
                System.out.println("⚠ Black color not found, clicking first color for testing");
                colorOptions.get(0).click();
                Thread.sleep(3000);
            }
            
        } catch (Exception e) {
            System.out.println("Error with color filter: " + e.getMessage());
        }
        
        // Check products after color filter
        System.out.println("\n📋 PRODUCTS AFTER COLOR FILTER:");
        try {
            List<WebElement> products = driver.findElements(By.xpath("//ul[contains(@class,'products-grid')]//li[contains(@class,'item')]"));
            System.out.println("Total products: " + products.size());
            
            if (products.size() > 0) {
                System.out.println("\n📦 CHECKING FIRST 3 PRODUCTS COLOR SWATCHES:");
                
                for (int p = 0; p < Math.min(3, products.size()); p++) {
                    WebElement product = products.get(p);
                    System.out.println("\n--- Product " + (p + 1) + " ---");
                    
                    // Find color swatches/options
                    List<WebElement> colorSwatches = product.findElements(By.xpath(".//ul[contains(@class,'configurable-swatch-list')]//li"));
                    System.out.println("Color swatches found: " + colorSwatches.size());
                    
                    for (int i = 0; i < colorSwatches.size(); i++) {
                        WebElement swatch = colorSwatches.get(i);
                        String className = swatch.getAttribute("class");
                        String title = swatch.getAttribute("title");
                        
                        // Check for anchor tag inside
                        try {
                            WebElement anchor = swatch.findElement(By.tagName("a"));
                            String anchorClass = anchor.getAttribute("class");
                            String border = anchor.getCssValue("border");
                            String borderColor = anchor.getCssValue("border-color");
                            String outline = anchor.getCssValue("outline");
                            String outlineColor = anchor.getCssValue("outline-color");
                            String boxShadow = anchor.getCssValue("box-shadow");
                            
                            System.out.println((i + 1) + ". Title: " + title);
                            System.out.println("   LI Class: " + className);
                            System.out.println("   Anchor Class: " + anchorClass);
                            System.out.println("   Border: " + border);
                            System.out.println("   Border Color: " + borderColor);
                            System.out.println("   Outline: " + outline);
                            System.out.println("   Outline Color: " + outlineColor);
                            System.out.println("   Box-shadow: " + boxShadow);
                            
                            // Check if it's selected (blue border)
                            if (borderColor.contains("0, 0, 255") || borderColor.contains("blue") || 
                                outlineColor.contains("0, 0, 255") || outlineColor.contains("blue") ||
                                boxShadow.contains("0, 0, 255") || boxShadow.contains("blue")) {
                                System.out.println("   ⭐ THIS COLOR IS SELECTED (BLUE BORDER)");
                            }
                            
                        } catch (Exception ex) {
                            System.out.println((i + 1) + ". LI Class: " + className + " | No anchor found");
                        }
                    }
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error checking products: " + e.getMessage());
        }
        
        // Find Price filter
        System.out.println("\n📋 PRICE FILTER:");
        try {
            // Look for price dropdown or links
            List<WebElement> priceOptions = driver.findElements(By.xpath("//dt[contains(text(),'Price')]/following-sibling::dd[1]//a"));
            System.out.println("Price options found: " + priceOptions.size());
            
            for (WebElement price : priceOptions) {
                String priceText = price.getText().trim();
                String href = price.getAttribute("href");
                System.out.println("  Price range: " + priceText + " | Href: " + href);
            }
            
            // Click first price option ($0.00 - $99.99)
            if (priceOptions.size() > 0) {
                System.out.println("\n📋 CLICKING FIRST PRICE OPTION:");
                WebElement firstPriceOption = priceOptions.get(0);
                System.out.println("Clicking: " + firstPriceOption.getText());
                firstPriceOption.click();
                Thread.sleep(3000);
                System.out.println("✓ Price filter applied");
                System.out.println("Current URL: " + driver.getCurrentUrl());
            }
            
        } catch (Exception e) {
            System.out.println("Error with price filter: " + e.getMessage());
        }
        
        // Check products after price filter
        System.out.println("\n📋 PRODUCTS AFTER PRICE FILTER:");
        try {
            List<WebElement> products = driver.findElements(By.xpath("//ul[contains(@class,'products-grid')]//li[contains(@class,'item')]"));
            System.out.println("Total products: " + products.size());
            
            for (int i = 0; i < Math.min(products.size(), 5); i++) {
                WebElement product = products.get(i);
                try {
                    WebElement priceElement = product.findElement(By.xpath(".//span[@class='price']"));
                    String priceText = priceElement.getText().trim();
                    System.out.println((i + 1) + ". Price: " + priceText);
                } catch (Exception e) {
                    System.out.println((i + 1) + ". Price not found");
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error checking products: " + e.getMessage());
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
