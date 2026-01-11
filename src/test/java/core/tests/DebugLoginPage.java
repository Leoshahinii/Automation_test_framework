package core.tests;

import core.globals.Globals;
import core.pages.HomePage;
import core.utilities.BaseInformation;
import core.utilities.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DEBUG TEST - Inspect Login Page Structure on Tealium
 */
public class DebugLoginPage {
    
    @Test
    public void inspectLoginPage() {
        WebDriver driver = BaseInformation.getDriver();
        HomePage homePage = new HomePage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING LOGIN PAGE");
        System.out.println("════════════════════════════════════════");
        
        // Navigate to home
        homePage.getUrl(Globals.baseUrl);
        
        // Accept cookies
        homePage.acceptCookies();
        
        // Find and click ACCOUNT link
        try {
            System.out.println("Looking for ACCOUNT link...");
            WebElement accountLink = driver.findElement(By.xpath("//a[contains(@class,'skip-link') and contains(@class,'skip-account')]"));
            accountLink.click();
            Thread.sleep(1000);
            
            // Look for Login link in dropdown
            System.out.println("Looking for Login link...");
            List<WebElement> links = driver.findElements(By.xpath("//div[@id='header-account']//a"));
            for (WebElement link : links) {
                String text = link.getText().trim();
                String href = link.getAttribute("href");
                System.out.println("  Link: '" + text + "' | Href: " + href);
                
                if (text.toLowerCase().contains("log in") || href.contains("/customer/account/login")) {
                    System.out.println("✓ Found login link, clicking...");
                    link.click();
                    break;
                }
            }
            
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Error navigating to login: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("✓ Current URL: " + driver.getCurrentUrl());
        System.out.println("✓ Page Title: " + driver.getTitle());
        
        // Take screenshot
        ScreenshotUtils.captureScreenshot(driver, "login_page");
        
        System.out.println("\n📋 ALL INPUT FIELDS ON LOGIN PAGE:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        System.out.println("Total inputs: " + inputs.size());
        for (int i = 0; i < inputs.size(); i++) {
            WebElement input = inputs.get(i);
            try {
                String type = input.getAttribute("type");
                String name = input.getAttribute("name");
                String id = input.getAttribute("id");
                String cssClass = input.getAttribute("class");
                String title = input.getAttribute("title");
                boolean displayed = input.isDisplayed();
                
                if (displayed) {
                    System.out.println(String.format("%d. Type: %s | Name: %s | ID: %s | Class: %s | Title: %s", 
                        (i + 1), type, name, id, cssClass, title));
                }
            } catch (Exception e) {
                // Skip invisible elements
            }
        }
        
        System.out.println("\n📋 ALL BUTTONS:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        System.out.println("Total buttons found: " + buttons.size());
        for (int i = 0; i < buttons.size(); i++) {
            WebElement button = buttons.get(i);
            try {
                String text = button.getText();
                String type = button.getAttribute("type");
                String cssClass = button.getAttribute("class");
                String title = button.getAttribute("title");
                boolean displayed = button.isDisplayed();
                
                if (displayed) {
                    System.out.println(String.format("%d. Text: '%s' | Type: %s | Class: %s | Title: %s", 
                        (i + 1), text, type, cssClass, title));
                }
            } catch (Exception e) {
                // Skip
            }
        }
        
        System.out.println("\n📋 ALL FORMS:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> forms = driver.findElements(By.tagName("form"));
        System.out.println("Forms found: " + forms.size());
        for (WebElement form : forms) {
            try {
                String action = form.getAttribute("action");
                String method = form.getAttribute("method");
                String id = form.getAttribute("id");
                System.out.println("  - Action: " + action);
                System.out.println("  - Method: " + method);
                System.out.println("  - ID: " + id);
                System.out.println("  ---");
            } catch (Exception e) {
                System.out.println("Error reading form: " + e.getMessage());
            }
        }
        
        System.out.println("\n📋 ALL LINKS:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        for (WebElement link : allLinks) {
            try {
                String text = link.getText().trim();
                String href = link.getAttribute("href");
                if (text.length() > 0 && link.isDisplayed() && 
                    (text.toLowerCase().contains("register") || 
                     text.toLowerCase().contains("forgot") ||
                     text.toLowerCase().contains("password"))) {
                    System.out.println("Link: '" + text + "' | Href: " + href);
                }
            } catch (Exception e) {
                // Skip
            }
        }
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ INSPECTION COMPLETE");
        System.out.println("════════════════════════════════════════");
        
        System.out.println("\n⏳  Browser will stay open for 10 seconds...");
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
