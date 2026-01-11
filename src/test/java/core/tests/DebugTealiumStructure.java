package core.tests;

import core.globals.Globals;
import core.utilities.BaseInformation;
import core.utilities.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DEBUG TEST - Inspekton strukturën e Tealium website
 * Printon të gjitha linkët për të identifikuar locator-ët e saktë
 */
public class DebugTealiumStructure {
    
    @Test
    public void inspectTealiumStructure() {
        WebDriver driver = BaseInformation.getDriver();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING TEALIUM STRUCTURE");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to Tealium
        driver.get(Globals.baseUrl);
        System.out.println("✓ Navigated to: " + driver.getCurrentUrl());
        System.out.println("✓ Page title: " + driver.getTitle());
        
        // Wait for page to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Take screenshot
        String screenshotPath = ScreenshotUtils.captureScreenshot(driver, "tealium_homepage");
        System.out.println("✓ Screenshot saved: " + screenshotPath);
        
        System.out.println("\n📋 ALL LINKS ON PAGE:");
        System.out.println("────────────────────────────────────────");
        
        // Find all links
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        int count = 0;
        for (WebElement link : allLinks) {
            String text = link.getText().trim();
            String href = link.getAttribute("href");
            String cssClass = link.getAttribute("class");
            
            // Only print visible and meaningful links
            if (link.isDisplayed() && (!text.isEmpty() || href != null)) {
                count++;
                System.out.println(String.format("%d. Text: '%s' | Href: %s | Class: %s", 
                    count, text, href, cssClass));
                
                // Stop after 50 links to avoid spam
                if (count >= 50) {
                    System.out.println("... (showing first 50 links)");
                    break;
                }
            }
        }
        
        System.out.println("\n📋 HEADER NAVIGATION:");
        System.out.println("────────────────────────────────────────");
        
        // Try common header selectors
        String[] headerSelectors = {
            "header a",
            "nav a",
            ".header a",
            ".navigation a",
            ".top-nav a",
            ".main-nav a",
            "#header a",
            ".navbar a"
        };
        
        for (String selector : headerSelectors) {
            try {
                List<WebElement> headerLinks = driver.findElements(By.cssSelector(selector));
                if (!headerLinks.isEmpty()) {
                    System.out.println("\n✓ Found links with selector: " + selector);
                    for (int i = 0; i < Math.min(10, headerLinks.size()); i++) {
                        WebElement link = headerLinks.get(i);
                        if (link.isDisplayed()) {
                            System.out.println("  - " + link.getText() + " | " + link.getAttribute("href"));
                        }
                    }
                }
            } catch (Exception e) {
                // Selector not found, skip
            }
        }
        
        System.out.println("\n📋 BUTTONS ON PAGE:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        count = 0;
        for (WebElement button : buttons) {
            if (button.isDisplayed()) {
                count++;
                String text = button.getText().trim();
                String type = button.getAttribute("type");
                String cssClass = button.getAttribute("class");
                System.out.println(String.format("%d. Text: '%s' | Type: %s | Class: %s", 
                    count, text, type, cssClass));
                
                if (count >= 20) {
                    System.out.println("... (showing first 20 buttons)");
                    break;
                }
            }
        }
        
        System.out.println("\n📋 INPUT FIELDS:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        count = 0;
        for (WebElement input : inputs) {
            String type = input.getAttribute("type");
            String name = input.getAttribute("name");
            String id = input.getAttribute("id");
            String placeholder = input.getAttribute("placeholder");
            
            count++;
            System.out.println(String.format("%d. Type: %s | Name: %s | ID: %s | Placeholder: %s", 
                count, type, name, id, placeholder));
            
            if (count >= 20) {
                System.out.println("... (showing first 20 inputs)");
                break;
            }
        }
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✅ INSPECTION COMPLETE");
        System.out.println("════════════════════════════════════════\n");
    }
    
    @AfterTest
    public void quit() {
        System.out.println("\n⏸️  Browser will stay open for 10 seconds for manual inspection...");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BaseInformation.quit();
    }
}
