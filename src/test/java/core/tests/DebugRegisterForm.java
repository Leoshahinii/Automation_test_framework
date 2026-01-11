package core.tests;

import core.globals.Globals;
import core.pages.RegisterPage;
import core.utilities.BaseInformation;
import core.utilities.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DEBUG TEST - Inspect Register Form Structure
 */
public class DebugRegisterForm {
    
    @Test
    public void inspectRegisterForm() {
        WebDriver driver = BaseInformation.getDriver();
        RegisterPage registerPage = new RegisterPage();
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔍 INSPECTING REGISTER FORM");
        System.out.println("════════════════════════════════════════");
        
        // Navigate and click register
        registerPage.getUrl(Globals.baseUrl);
        registerPage.clickRegisterButton();
        
        // Wait for form to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("✓ Current URL: " + driver.getCurrentUrl());
        System.out.println("✓ Page Title: " + driver.getTitle());
        
        // Take screenshot
        ScreenshotUtils.captureScreenshot(driver, "register_form");
        
        System.out.println("\n📋 ALL INPUT FIELDS ON REGISTER FORM:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        for (int i = 0; i < inputs.size(); i++) {
            WebElement input = inputs.get(i);
            String type = input.getAttribute("type");
            String name = input.getAttribute("name");
            String id = input.getAttribute("id");
            String cssClass = input.getAttribute("class");
            String placeholder = input.getAttribute("placeholder");
            
            System.out.println(String.format("%d. Type: %s | Name: %s | ID: %s | Class: %s | Placeholder: %s", 
                (i + 1), type, name, id, cssClass, placeholder));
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
                
                System.out.println(String.format("%d. Text: '%s' | Type: %s | Class: %s | Title: %s | Displayed: %s", 
                    (i + 1), text, type, cssClass, title, displayed));
            } catch (Exception e) {
                System.out.println(i + 1 + ". Error reading button: " + e.getMessage());
            }
        }
        
        // Check specifically for submit buttons and buttons with text REGISTER
        System.out.println("\n🔍 SEARCHING FOR REGISTER/SUBMIT BUTTONS:");
        try {
            List<WebElement> submitBtns = driver.findElements(By.xpath("//button[@type='submit']"));
            System.out.println("Buttons with type=submit: " + submitBtns.size());
            for (WebElement btn : submitBtns) {
                System.out.println("  - Text: '" + btn.getText() + "' | Displayed: " + btn.isDisplayed());
            }
        } catch (Exception e) {
            System.out.println("Error finding submit buttons: " + e.getMessage());
        }
        
        try {
            List<WebElement> registerBtns = driver.findElements(By.xpath("//*[contains(text(),'REGISTER')]"));
            System.out.println("Elements containing 'REGISTER': " + registerBtns.size());
            for (WebElement btn : registerBtns) {
                System.out.println("  - Tag: " + btn.getTagName() + " | Text: '" + btn.getText() + "' | Displayed: " + btn.isDisplayed());
            }
        } catch (Exception e) {
            System.out.println("Error finding REGISTER elements: " + e.getMessage());
        }
        
        // Check form element
        System.out.println("\n🔍 FORM ELEMENT:");
        try {
            List<WebElement> forms = driver.findElements(By.tagName("form"));
            System.out.println("Forms found: " + forms.size());
            for (WebElement form : forms) {
                System.out.println("  - Action: " + form.getAttribute("action"));
                System.out.println("  - Method: " + form.getAttribute("method"));
                System.out.println("  - ID: " + form.getAttribute("id"));
            }
        } catch (Exception e) {
            System.out.println("Error finding forms: " + e.getMessage());
        }
        
        System.out.println("\n📋 ALL LABELS:");
        System.out.println("────────────────────────────────────────");
        
        List<WebElement> labels = driver.findElements(By.tagName("label"));
        for (WebElement label : labels) {
            if (label.isDisplayed()) {
                String forAttr = label.getAttribute("for");
                String text = label.getText().trim();
                if (!text.isEmpty()) {
                    System.out.println("Text: '" + text + "' | For: " + forAttr);
                }
            }
        }
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✅ INSPECTION COMPLETE");
        System.out.println("════════════════════════════════════════\n");
    }
    
    @AfterTest
    public void quit() {
        System.out.println("\n⏸️  Browser will stay open for 10 seconds...");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BaseInformation.quit();
    }
}
