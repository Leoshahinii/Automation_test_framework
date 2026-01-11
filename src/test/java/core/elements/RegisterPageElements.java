package core.elements;

import core.utilities.BaseInformation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPageElements {
    public RegisterPageElements(){

        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    // ★★★ TEALIUM E-COMMERCE LOCATORS ★★★
    // Register Page Web Elements
    // On Tealium, first click "ACCOUNT" link, then "Create an Account" on account page
    @FindBy(xpath = "//a[contains(text(),'ACCOUNT') or contains(@class,'skip-account')]")
    public  WebElement accountLink;
    
    @FindBy(xpath = "//a[contains(text(),'Create an Account') or contains(text(),'Register') or @title='Create an Account']")
    public  WebElement registerButton;

    @FindBy(css = "input[name='firstname']")
    public  WebElement firstNameInput;

    @FindBy(css = "input[name='lastname']")
    public  WebElement lastNameInput;

    @FindBy(css = "input[name='email']")
    public  WebElement emailInput;

    @FindBy(css = "input[name='password']")
    public  WebElement password;

    @FindBy(css = "input[name='confirmation']")
    public  WebElement confirmPassword;

    // Remember Me checkbox
    @FindBy(css = "input[name='persistent_remember_me'], input[id*='remember_me']")
    public  WebElement rememberMeCheckbox;

    // Submit button for registration - simpler locator
    @FindBy(xpath = "//button[contains(text(),'REGISTER')]")
    public WebElement registerButtonForm;

    // Success verification - check for account/dashboard or logout link
    @FindBy(xpath = "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'log out') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'logout') or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sign out')]")
    public  WebElement logOutLink;

}
