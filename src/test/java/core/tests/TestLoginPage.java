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
 * Test Register + Auto-Login Functionality on Tealium E-commerce Demo
 * Tealium automatically logs in users after successful registration
 */
public class TestLoginPage {
    
    private String testEmail;
    private String testPassword = Globals.password; // test123
    
    @Test
    public void testRegisterAndAutoLogin() {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("🔐 TESTING REGISTER + AUTO-LOGIN");
        System.out.println("════════════════════════════════════════");
        
        // Generate unique email for this test
        testEmail = "testuser" + System.currentTimeMillis() + "@gmail.com";
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Accept cookies
        homePage.acceptCookies();
        
        System.out.println("\n--- REGISTER NEW USER ---");
        // Register new user
        RegisterPage registerPage = new RegisterPage();
        registerPage.clickRegisterButton();
        
        registerPage.setFirstName("Test");
        registerPage.setLastName("User");
        registerPage.setEmailExact(testEmail);
        registerPage.setPassword();
        registerPage.setConfirmPassword();
        registerPage.clickRememberMe();
        registerPage.clickRegisterButtonForm();
        
        // Verify registration and auto-login
        boolean registerSuccess = registerPage.checkRegister();
        Assert.assertTrue(registerSuccess, "Registration should be successful");
        System.out.println("✓ Registration successful");
        
        // Wait a bit
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify user is logged in (check for account page or logout link)
        AccountLoginPage loginPage = new AccountLoginPage();
        boolean isLoggedIn = loginPage.isLoginSuccessful();
        Assert.assertTrue(isLoggedIn, "User should be automatically logged in after registration");
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ REGISTER + AUTO-LOGIN TEST PASSED");
        System.out.println("  Email: " + testEmail);
        System.out.println("  Password: " + testPassword);
        System.out.println("  Status: Logged in automatically");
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
