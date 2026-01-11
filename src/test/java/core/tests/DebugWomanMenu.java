package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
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
 * DEBUG TEST - Inspect Woman Menu and Product Hover Structure
 */
public class DebugWomanMenu {
    
    @Test
    public void inspectWomanMenu() {
        WebDriver driver = BaseInformation.getDriver();
        HomePage homePage = new HomePage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING WOMAN MENU & PRODUCTS");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to home
        homePage.getUrl(Globals.baseUrl);
        homePage.acceptCookies();
        
        // Find Woman menu
        System.out.println("\n📋 LOOKING FOR WOMAN MENU:");
        try {
            List<WebElement> navLinks = driver.findElements(By.xpath("//nav[@id='nav']//a"));
            for (WebElement link : navLinks) {
                String text = link.getText().trim();
                String href = link.getAttribute("href");
                String className = link.getAttribute("class");
                if (!text.isEmpty()) {
                    System.out.println("Nav Link: '" + text + "' | Href: " + href + " | Class: " + className);
                }
            }
        } catch (Exception e) {
            System.out.println("Error finding nav links: " + e.getMessage());
        }
        
        // Hover over Woman
        System.out.println("\n📋 HOVERING OVER WOMAN:");
        try {
            // Use simpler XPath without nav id
            WebElement womanLink = driver.findElement(By.xpath("//a[text()='WOMEN']"));
            Actions actions = new Actions(driver);
            actions.moveToElement(womanLink).perform();
            Thread.sleep(2000);
            System.out.println("✓ Hovered over WOMEN link");
            
            // Find submenu items
            System.out.println("\n📋 SUBMENU ITEMS:");
            List<WebElement> submenuItems = driver.findElements(By.xpath("//ul[contains(@class,'level0')]//a"));
            for (WebElement item : submenuItems) {
                try {
                    if (item.isDisplayed()) {
                        String text = item.getText().trim();
                        String href = item.getAttribute("href");
                        if (!text.isEmpty()) {
                            System.out.println("  - '" + text + "' | Href: " + href);
                        }
                    }
                } catch (Exception e) {
                    // Skip
                }
            }
            
            // Look for "View All Woman" or similar
            System.out.println("\n📋 LOOKING FOR 'VIEW ALL' OR CATEGORY LINKS:");
            List<WebElement> allLinks = driver.findElements(By.xpath("//a[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'view all')]"));
            if (allLinks.size() > 0) {
                for (WebElement link : allLinks) {
                    if (link.isDisplayed()) {
                        System.out.println("Found: '" + link.getText() + "' | Href: " + link.getAttribute("href"));
                    }
                }
                allLinks.get(0).click();
                System.out.println("✓ Clicked 'View All'");
            } else {
                // Just click main Women link
                System.out.println("'View All' not found, clicking main WOMEN link...");
                womanLink.click();
            }
            
            Thread.sleep(3000);
            System.out.println("✓ Navigated to Women category");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
        } catch (Exception e) {
            System.out.println("Error with Woman menu: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Find products
        System.out.println("\n📋 PRODUCTS ON PAGE:");
        try {
            List<WebElement> products = driver.findElements(By.xpath("//ul[contains(@class,'products-grid')]//li[contains(@class,'item')]"));
            System.out.println("Total products found: " + products.size());
            
            if (products.size() > 0) {
                WebElement firstProduct = products.get(0);
                System.out.println("\n📦 FIRST PRODUCT DETAILS:");
                
                // Get product image
                WebElement productImage = null;
                try {
                    productImage = firstProduct.findElement(By.xpath(".//a[contains(@class,'product-image')]//img"));
                    System.out.println("Product image src: " + productImage.getAttribute("src"));
                } catch (Exception e) {
                    System.out.println("Product image not found");
                }
                
                // Get product link
                WebElement productLink = null;
                try {
                    productLink = firstProduct.findElement(By.xpath(".//a[contains(@class,'product-image')]"));
                    System.out.println("Product link href: " + productLink.getAttribute("href"));
                    System.out.println("Product link class: " + productLink.getAttribute("class"));
                } catch (Exception e) {
                    System.out.println("Product link not found");
                }
                
                // Get product name
                try {
                    WebElement productName = firstProduct.findElement(By.xpath(".//h2[@class='product-name']//a"));
                    System.out.println("Product name: " + productName.getText());
                } catch (Exception e) {
                    try {
                        WebElement productName = firstProduct.findElement(By.xpath(".//a[@class='product-name']"));
                        System.out.println("Product name: " + productName.getText());
                    } catch (Exception e2) {
                        System.out.println("Product name not found");
                    }
                }
                
                // Get styles before hover (check on image element)
                if (productImage != null) {
                    System.out.println("\n🎨 IMAGE STYLES BEFORE HOVER:");
                    String opacityBefore = productImage.getCssValue("opacity");
                    String transformBefore = productImage.getCssValue("transform");
                    String filterBefore = productImage.getCssValue("filter");
                    System.out.println("Opacity: " + opacityBefore);
                    System.out.println("Transform: " + transformBefore);
                    System.out.println("Filter: " + filterBefore);
                    
                    // Hover over product
                    System.out.println("\n🖱️ HOVERING OVER FIRST PRODUCT:");
                    Actions actions = new Actions(driver);
                    actions.moveToElement(productLink != null ? productLink : firstProduct).perform();
                    Thread.sleep(2000);
                    
                    // Get styles after hover
                    System.out.println("\n🎨 IMAGE STYLES AFTER HOVER:");
                    String opacityAfter = productImage.getCssValue("opacity");
                    String transformAfter = productImage.getCssValue("transform");
                    String filterAfter = productImage.getCssValue("filter");
                    System.out.println("Opacity: " + opacityAfter);
                    System.out.println("Transform: " + transformAfter);
                    System.out.println("Filter: " + filterAfter);
                    
                    // Compare
                    System.out.println("\n📊 COMPARISON:");
                    System.out.println("Opacity changed: " + !opacityBefore.equals(opacityAfter) + " (" + opacityBefore + " → " + opacityAfter + ")");
                    System.out.println("Transform changed: " + !transformBefore.equals(transformAfter));
                    System.out.println("Filter changed: " + !filterBefore.equals(filterAfter));
                }
                
                // Also check product link styles
                if (productLink != null) {
                    System.out.println("\n🎨 LINK STYLES:");
                    String borderBefore = productLink.getCssValue("border");
                    String boxShadowBefore = productLink.getCssValue("box-shadow");
                    System.out.println("Border: " + borderBefore);
                    System.out.println("Box-shadow: " + boxShadowBefore);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error finding products: " + e.getMessage());
            e.printStackTrace();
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
