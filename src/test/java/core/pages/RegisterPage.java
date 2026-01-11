package core.pages;


import core.elements.RegisterPageElements;
import core.globals.Globals;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    RegisterPageElements registerPageElements =  new RegisterPageElements();

    public RegisterPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        System.out.println("════════════════════════════════════════");
        System.out.println("📍 NAVIGATING TO: " + url);
        System.out.println("════════════════════════════════════════");
        BaseInformation.getDriver().get(url);
    }
    public void clickRegisterButton(){
        // Step 1: Click ACCOUNT link in header
        System.out.println("Step 1: Clicking ACCOUNT link...");
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(registerPageElements.accountLink)
                .click();
        
        // Wait for dropdown/page to load
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 2: Click "Create an Account" / Register link
        System.out.println("Step 2: Clicking Create an Account link...");
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(registerPageElements.registerButton)
                .click();
        
        // Wait for register form to fully load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("✓ Register form loaded. URL: " + BaseInformation.getDriver().getCurrentUrl());
    }

    public void setFirstName(String firstName){
        System.out.println("Setting first name: " + firstName);
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.firstNameInput)
                .sendKeys(firstName);
    }

    public void setLastName(String lastName){
        basePageObject
                .getWebElementUtils()
                .sendKeysToElementWithWait(registerPageElements.lastNameInput,lastName,2);
    }

    public void setEmail(String email){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.emailInput)
                .sendKeys(email+Math.random()+"@gmail.com");
    }
    
    public void setEmailExact(String fullEmail){
        System.out.println("Setting exact email: " + fullEmail);
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.emailInput)
                .clear();
        registerPageElements.emailInput.sendKeys(fullEmail);
    }

    public void setPassword(){
        registerPageElements.password.sendKeys(Globals.password);

    }

    public void setConfirmPassword(){
        registerPageElements.confirmPassword.sendKeys(Globals.confirmPassword);
    }

    public void clickRememberMe(){
        try {
            System.out.println("Clicking Remember Me checkbox...");
            WebElement rememberMe = basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(registerPageElements.rememberMeCheckbox);
            
            // Use JavaScript to click to avoid interception
            JavascriptExecutor js = (JavascriptExecutor) BaseInformation.getDriver();
            js.executeScript("arguments[0].click();", rememberMe);
            
            System.out.println("✓ Remember Me checked");
        } catch (Exception e) {
            System.out.println("⚠ Remember Me checkbox not found: " + e.getMessage());
        }
    }

    public void clickRegisterButtonForm(){
        try {
            System.out.println("Clicking REGISTER button...");
            
            // Use title attribute and form ID to find the button more reliably
            WebElement button = BaseInformation.getDriver()
                    .findElement(By.xpath("//form[@id='form-validate']//button[@type='submit' and @title='Register']"));
            
            // Scroll into view first
            JavascriptExecutor js = (JavascriptExecutor) BaseInformation.getDriver();
            js.executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(500);
            
            // Wait for clickability
            new WebDriverWait(BaseInformation.getDriver(), Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(button));
            
            // Click using JavaScript to avoid any interception
            js.executeScript("arguments[0].click();", button);
            
            System.out.println("✓ REGISTER button clicked");
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("✗ Could not click REGISTER button: " + e.getMessage());
            throw new RuntimeException("Failed to submit registration form", e);
        }
    }

    public boolean checkRegister(){
        try {
            String currentUrl = BaseInformation.getDriver().getCurrentUrl();
            System.out.println("Current URL after registration: " + currentUrl);
            
            // Check for validation errors on the page
            try {
                var errorElements = BaseInformation.getDriver().findElements(
                    org.openqa.selenium.By.cssSelector(".field-validation-error, .message-error, .validation-summary-errors")
                );
                if (!errorElements.isEmpty()) {
                    System.out.println("⚠ Validation errors found:");
                    for (var error : errorElements) {
                        if (error.isDisplayed()) {
                            System.out.println("  - " + error.getText());
                        }
                    }
                }
            } catch (Exception e) {
                // No errors found
            }
            
            // Method 1: Check if URL changed from register page (most reliable)
            if (!currentUrl.contains("/register")) {
                System.out.println("✓ Registration successful - redirected away from register page");
                return true;
            }
            
            // Method 2: Check if URL contains account page
            if (currentUrl.contains("customer/account") || currentUrl.contains("/account")) {
                System.out.println("✓ Registration successful - URL contains account page");
                return true;
            }
            
            // Method 3: Try to find Log Out link
            try {
                boolean logOutVisible = basePageObject
                        .getWaitUtils()
                        .waitForElementVisible(registerPageElements.logOutLink)
                        .isDisplayed();
                if (logOutVisible) {
                    System.out.println("✓ Registration successful - Log Out link found");
                    return true;
                }
            } catch (Exception e) {
                // Log Out link not found
            }
            
            System.out.println("✗ Registration appears to have failed - still on register page");
            return false;
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
