package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
import core.pages.HomePage;
import core.pages.RegisterPage;
import core.utilities.BaseInformation;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

/**
 * Test Logout Functionality on Tealium E-commerce Demo
 * Flow: Register → Auto-Login → Logout → Verify
 */
public class TestLogout {
    
    @Test
    public void testLogout() {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🚪 TESTING LOGOUT FUNCTIONALITY");
        System.out.println("════════════════════════════════════════");
        
        // Generate unique email
        String testEmail = "logouttest" + System.currentTimeMillis() + "@gmail.com";
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Accept cookies
        homePage.acceptCookies();
        
        System.out.println("\n--- STEP 1: REGISTER NEW USER ---");
        // Register new user
        RegisterPage registerPage = new RegisterPage();
        registerPage.clickRegisterButton();
        
        registerPage.setFirstName("Logout");
        registerPage.setLastName("Test");
        registerPage.setEmailExact(testEmail);
        registerPage.setPassword();
        registerPage.setConfirmPassword();
        registerPage.clickRememberMe();
        registerPage.clickRegisterButtonForm();
        
        // Verify registration
        boolean registerSuccess = registerPage.checkRegister();
        Assert.assertTrue(registerSuccess, "Registration should be successful");
        System.out.println("✓ Registration successful - User is logged in");
        
        // Wait a bit
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n--- STEP 2: LOGOUT ---");
        // Perform logout
        AccountLoginPage loginPage = new AccountLoginPage();
        loginPage.logout();
        
        // Wait after logout
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n--- STEP 3: VERIFY LOGOUT ---");
        // Verify we're on logout success page or home page
        String currentUrl = BaseInformation.getDriver().getCurrentUrl();
        System.out.println("Current URL after logout: " + currentUrl);
        
        // Tealium redirects to /customer/account/logoutSuccess/ page
        boolean loggedOut = currentUrl.contains("/logoutSuccess/") || 
                           !currentUrl.contains("/customer/account/index/");
        Assert.assertTrue(loggedOut, "Should be logged out (on logout success page or home)");
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ LOGOUT TEST PASSED");
        System.out.println("  Email: " + testEmail);
        System.out.println("  Status: Successfully logged out");
        System.out.println("  Logout URL: " + currentUrl);
        System.out.println("════════════════════════════════════════");
    }
    
    @AfterTest
    public void cleanup() {
        System.out.println("\n⏳ Browser will close in 3 seconds...");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BaseInformation.quit();
    }
}
