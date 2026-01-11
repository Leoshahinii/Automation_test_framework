package core.pages;

import core.elements.LoginPageElements;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/**
 * Account Login Page for Tealium E-commerce Demo
 */
public class AccountLoginPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    LoginPageElements loginPageElements = new LoginPageElements();

    public AccountLoginPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        System.out.println("════════════════════════════════════════");
        System.out.println("📍 NAVIGATING TO: " + url);
        System.out.println("════════════════════════════════════════");
        BaseInformation.getDriver().get(url);
    }
    
    /**
     * Navigate to login page via ACCOUNT dropdown
     */
    public void clickLoginLink(){
        // Step 1: Click ACCOUNT link in header
        System.out.println("Step 1: Clicking ACCOUNT link...");
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(loginPageElements.accountLink)
                .click();
        
        // Wait for dropdown to appear
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 2: Click "Log In" link
        System.out.println("Step 2: Clicking Log In link...");
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(loginPageElements.loginLink)
                .click();
        
        // Wait for login form to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("✓ Login form loaded. URL: " + BaseInformation.getDriver().getCurrentUrl());
    }

    public void setEmail(String email){
        System.out.println("Setting email: " + email);
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(loginPageElements.emailInput)
                .clear();
        loginPageElements.emailInput.sendKeys(email);
    }

    public void setPassword(String password){
        System.out.println("Setting password: " + "*".repeat(password.length()));
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(loginPageElements.passwordInput)
                .clear();
        loginPageElements.passwordInput.sendKeys(password);
    }

    public void clickRememberMe(){
        try {
            System.out.println("Checking Remember Me...");
            WebElement rememberMe = basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(loginPageElements.rememberMeCheckbox);
            
            // Use JavaScript to avoid interception
            JavascriptExecutor js = (JavascriptExecutor) BaseInformation.getDriver();
            js.executeScript("arguments[0].click();", rememberMe);
            
            System.out.println("✓ Remember Me checked");
        } catch (Exception e) {
            System.out.println("⚠ Remember Me checkbox not found: " + e.getMessage());
        }
    }

    public void clickLoginButton(){
        try {
            System.out.println("Clicking LOGIN button...");
            
            WebElement button = loginPageElements.loginButton;
            
            // Scroll into view first
            JavascriptExecutor js = (JavascriptExecutor) BaseInformation.getDriver();
            js.executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(500);
            
            // Click using JavaScript to avoid any interception
            js.executeScript("arguments[0].click();", button);
            
            System.out.println("✓ LOGIN button clicked");
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("✗ Could not click LOGIN button: " + e.getMessage());
            throw new RuntimeException("Failed to submit login form", e);
        }
    }

    public void login(String email, String password){
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }
    
    public void loginWithRememberMe(String email, String password){
        setEmail(email);
        setPassword(password);
        clickRememberMe();
        clickLoginButton();
    }

    public boolean isLoginSuccessful(){
        try {
            String currentUrl = BaseInformation.getDriver().getCurrentUrl();
            System.out.println("Current URL after login: " + currentUrl);
            
            // Check if redirected to account page
            if (currentUrl.contains("/customer/account/") && !currentUrl.contains("/login")) {
                System.out.println("✓ Login successful - redirected to account page");
                return true;
            }
            
            // Alternative: Check for welcome message or logout link
            try {
                Thread.sleep(1000);
                if (BaseInformation.getDriver().findElements(
                        org.openqa.selenium.By.xpath("//a[contains(@href,'/customer/account/logout')]")).size() > 0) {
                    System.out.println("✓ Login successful - logout link found");
                    return true;
                }
            } catch (Exception e) {
                // Continue
            }
            
            return false;
        } catch (Exception e) {
            System.out.println("✗ Login verification failed: " + e.getMessage());
            return false;
        }
    }

    public void clickForgotPassword(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(loginPageElements.forgotPasswordLink)
                .click();
    }
    
    public void logout(){
        try {
            System.out.println("Logging out...");
            
            // Step 1: Click ACCOUNT link to open dropdown
            System.out.println("Opening ACCOUNT dropdown...");
            WebElement accountLink = basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(loginPageElements.accountLink);
            accountLink.click();
            
            // Wait for dropdown to appear
            Thread.sleep(1000);
            
            // Step 2: Click Log Out link
            System.out.println("Clicking Log Out link...");
            WebElement logoutLink = basePageObject
                    .getWaitUtils()
                    .waitForElementClickable(loginPageElements.logoutLink);
            logoutLink.click();
            
            Thread.sleep(2000);
            System.out.println("✓ Logged out successfully");
        } catch (Exception e) {
            System.out.println("⚠ Could not logout: " + e.getMessage());
        }
    }
}
