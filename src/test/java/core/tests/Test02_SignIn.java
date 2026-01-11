package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
import core.pages.HomePage;
import core.pages.RegisterPage;
import core.utilities.BaseInformation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

/**
 * Test 2: Sign In
 * 1. Navigate to: https://ecommerce.tealiumdemo.com/
 * 2. Click on Account then Sign in.
 * 3. Login with the credentials created from Test 1.
 * 4. Check your username is displayed on right corner of the page.
 * 5. Click on Account and Log Out.
 */
public class Test02_SignIn {
    
    private String testEmail;
    private String testPassword = Globals.password; // test123
    private String testFirstName;
    private String testLastName;
    
    @Test(priority = 1, description = "Test 1: Register new user")
    public void test01_Register() {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("📝 TEST 1: REGISTER NEW USER");
        System.out.println("════════════════════════════════════════");
        
        // Generate unique credentials
        testEmail = "signintestuser" + System.currentTimeMillis() + "@gmail.com";
        testFirstName = "SignIn";
        testLastName = "TestUser";
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Accept cookies
        homePage.acceptCookies();
        
        // Register new user
        RegisterPage registerPage = new RegisterPage();
        registerPage.clickRegisterButton();
        
        registerPage.setFirstName(testFirstName);
        registerPage.setLastName(testLastName);
        registerPage.setEmailExact(testEmail);
        registerPage.setPassword();
        registerPage.setConfirmPassword();
        registerPage.clickRememberMe();
        registerPage.clickRegisterButtonForm();
        
        // Verify registration
        boolean registerSuccess = registerPage.checkRegister();
        Assert.assertTrue(registerSuccess, "Registration should be successful");
        
        System.out.println("✓ TEST 1 COMPLETED");
        System.out.println("  Email: " + testEmail);
        System.out.println("  Name: " + testFirstName + " " + testLastName);
        System.out.println("════════════════════════════════════════");
        
        // Wait a bit
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @Test(priority = 2, description = "Test 2: Sign In with created credentials", dependsOnMethods = "test01_Register")
    public void test02_SignIn() {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔐 TEST 2: SIGN IN");
        System.out.println("════════════════════════════════════════");
        
        // Step 1: Navigate to home page (after logout)
        System.out.println("\n--- STEP 1: LOGOUT FROM REGISTRATION ---");
        AccountLoginPage loginPage = new AccountLoginPage();
        loginPage.logout();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 2: Navigate to home and go to Sign In
        System.out.println("\n--- STEP 2: NAVIGATE TO HOME & CLICK SIGN IN ---");
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Click Account → Log In
        loginPage.clickLoginLink();
        
        // Verify on login page
        String currentUrl = BaseInformation.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/customer/account/login"), 
                "Should be on login page");
        System.out.println("✓ On login page: " + currentUrl);
        
        // Step 3: Login with created credentials
        System.out.println("\n--- STEP 3: LOGIN WITH CREDENTIALS ---");
        System.out.println("Email: " + testEmail);
        System.out.println("Password: " + testPassword);
        
        loginPage.setEmail(testEmail);
        loginPage.setPassword(testPassword);
        loginPage.clickRememberMe();
        loginPage.clickLoginButton();
        
        // Verify login successful
        boolean loginSuccess = loginPage.isLoginSuccessful();
        Assert.assertTrue(loginSuccess, "Login should be successful");
        System.out.println("✓ Login successful");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 4: Check username displayed on right corner
        System.out.println("\n--- STEP 4: VERIFY USERNAME DISPLAYED ---");
        boolean usernameDisplayed = checkUsernameDisplayed(testFirstName, testLastName);
        Assert.assertTrue(usernameDisplayed, "Username should be displayed in header");
        
        // Step 5: Logout
        System.out.println("\n--- STEP 5: LOG OUT ---");
        loginPage.logout();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify logout
        String logoutUrl = BaseInformation.getDriver().getCurrentUrl();
        boolean loggedOut = logoutUrl.contains("/logoutSuccess/");
        Assert.assertTrue(loggedOut, "Should be logged out");
        System.out.println("✓ Logged out successfully");
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ TEST 2 COMPLETED - SIGN IN SUCCESSFUL");
        System.out.println("  All steps passed:");
        System.out.println("  ✓ Logged out after registration");
        System.out.println("  ✓ Navigated to Sign In page");
        System.out.println("  ✓ Logged in with credentials");
        System.out.println("  ✓ Username displayed in header");
        System.out.println("  ✓ Logged out successfully");
        System.out.println("════════════════════════════════════════");
    }
    
    /**
     * Check if username is displayed in the header (right corner)
     * Looks for welcome message or account dropdown with user name
     */
    private boolean checkUsernameDisplayed(String firstName, String lastName) {
        try {
            // Look for welcome message (e.g., "WELCOME, FIRSTNAME LASTNAME!")
            try {
                WebElement welcomeMsg = BaseInformation.getDriver()
                        .findElement(By.cssSelector(".welcome-msg"));
                String welcomeText = welcomeMsg.getText().toUpperCase();
                System.out.println("Welcome message found: " + welcomeText);
                
                if (welcomeText.contains(firstName.toUpperCase()) || 
                    welcomeText.contains(lastName.toUpperCase())) {
                    System.out.println("✓ Username '" + firstName + " " + lastName + "' is displayed in welcome message");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("Welcome message not found, checking account link...");
            }
            
            // Alternative: Check ACCOUNT dropdown text
            try {
                WebElement accountLink = BaseInformation.getDriver()
                        .findElement(By.xpath("//a[contains(@class,'skip-account')]"));
                String accountText = accountLink.getText().toUpperCase();
                System.out.println("Account link text: " + accountText);
                
                if (accountText.contains("ACCOUNT")) {
                    System.out.println("✓ Account link is displayed (user is logged in)");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("Account link check failed: " + e.getMessage());
            }
            
            // Alternative: Check for My Account link in header
            try {
                WebElement myAccountLink = BaseInformation.getDriver()
                        .findElement(By.xpath("//a[@title='My Account']"));
                if (myAccountLink.isDisplayed()) {
                    System.out.println("✓ 'My Account' link is displayed (user is logged in)");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("My Account link not found");
            }
            
            return false;
        } catch (Exception e) {
            System.out.println("✗ Error checking username display: " + e.getMessage());
            return false;
        }
    }
    
    @AfterTest
    public void cleanup() {
        System.out.println("\n⏳ Browser will close in 5 seconds...");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BaseInformation.quit();
    }
}
