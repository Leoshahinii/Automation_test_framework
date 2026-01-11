package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Login Page Elements for Tealium E-commerce Demo
 * URL: https://ecommerce.tealiumdemo.com/customer/account/login/
 */
public class LoginPageElements {
    public LoginPageElements(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // ACCOUNT dropdown link in header
    @FindBy(xpath = "//a[contains(@class,'skip-link') and contains(@class,'skip-account')]")
    public WebElement accountLink;
    
    // Login link inside ACCOUNT dropdown
    @FindBy(xpath = "//div[@id='header-account']//a[contains(@href,'/customer/account/login')]")
    public WebElement loginLink;
    
    // Email input field
    @FindBy(css = "input[name='login[username]']")
    public WebElement emailInput;

    // Password input field
    @FindBy(css = "input[name='login[password]']")
    public WebElement passwordInput;

    // Remember Me checkbox
    @FindBy(css = "input[name='persistent_remember_me']")
    public WebElement rememberMeCheckbox;

    // Login button
    @FindBy(xpath = "//form[@id='login-form']//button[@type='submit' and @title='Login']")
    public WebElement loginButton;

    // Links
    @FindBy(xpath = "//a[contains(@href,'/customer/account/forgotpassword')]")
    public WebElement forgotPasswordLink;

    @FindBy(xpath = "//a[contains(@href,'/customer/account/create')]")
    public WebElement createAccountLink;

    // Success Indicators (after login)
    @FindBy(css = ".welcome-msg")
    public WebElement welcomeMessage;
    
    @FindBy(xpath = "//a[contains(@href,'/customer/account/logout')]")
    public WebElement logoutLink;
}
