package core.tests;

import core.globals.Globals;
import core.pages.HomePage;
import core.pages.RegisterPage;
import core.utilities.BaseInformation;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class TestRegisterPage {
    HomePage homePage = new HomePage();
    RegisterPage registerPage = new RegisterPage();
    
    @AfterTest
    public void quit(){
        BaseInformation.quit();
    }
    
    @Test
    public void test(){
        // Navigate to homepage
        homePage.getUrl(Globals.baseUrl);
        
        // Accept cookies first
        homePage.acceptCookies();
        
        // Now proceed with registration
        registerPage.clickRegisterButton();
        
        // Use real data: Leonardo Shahini, leoshahini3@gmail.com
        registerPage.setFirstName("Leonardo");
        registerPage.setLastName("Shahini");
        registerPage.setEmail("leoshahini3");  // Will add @gmail.com and random
        registerPage.setPassword();
        registerPage.setConfirmPassword();
        
        // Check Remember Me
        registerPage.clickRememberMe();
        
        registerPage.clickRegisterButtonForm();
        
        Assert.assertTrue(registerPage.checkRegister());
    }
}
