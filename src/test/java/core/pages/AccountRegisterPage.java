package core.pages;

import core.elements.RegisterPageElements;
import core.globals.Globals;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import org.openqa.selenium.support.PageFactory;

/**
 * AccountRegisterPage - Page Object për faqen e regjistrimit
 * (Emërtim i ri për qartësi, por përdor të njëjtat elements si RegisterPage)
 */
public class AccountRegisterPage {
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    RegisterPageElements registerPageElements = new RegisterPageElements();

    public AccountRegisterPage(){
        PageFactory.initElements(BaseInformation.getDriver(), this);
    }

    public void getUrl(String url){
        BaseInformation.getDriver().get(url);
    }

    /**
     * Kliko në linkun "Register" në header
     */
    public void clickRegisterButton(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(registerPageElements.registerButton)
                .click();
    }

    /**
     * Vendos emrin
     */
    public void setFirstName(String firstName){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.firstNameInput)
                .sendKeys(firstName);
    }

    /**
     * Vendos mbiemrin
     */
    public void setLastName(String lastName){
        basePageObject
                .getWebElementUtils()
                .sendKeysToElementWithWait(registerPageElements.lastNameInput, lastName, 2);
    }

    /**
     * Vendos email (shton random string për unike email)
     */
    public void setEmail(String email){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.emailInput)
                .sendKeys(email + Math.random() + "@gmail.com");
    }

    /**
     * Vendos email pa random (për test specifike)
     */
    public void setEmailExact(String email){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.emailInput)
                .sendKeys(email);
    }

    /**
     * Vendos password nga Globals
     */
    public void setPassword(){
        registerPageElements.password.sendKeys(Globals.password);
    }

    /**
     * Vendos password specifik
     */
    public void setPassword(String password){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.password)
                .sendKeys(password);
    }

    /**
     * Vendos confirm password nga Globals
     */
    public void setConfirmPassword(){
        registerPageElements.confirmPassword.sendKeys(Globals.confirmPassword);
    }

    /**
     * Vendos confirm password specifik
     */
    public void setConfirmPassword(String confirmPassword){
        basePageObject
                .getWaitUtils()
                .waitForElementVisible(registerPageElements.confirmPassword)
                .sendKeys(confirmPassword);
    }

    /**
     * Kliko në butonin "Register" në formë
     */
    public void clickRegisterButtonForm(){
        basePageObject
                .getWaitUtils()
                .waitForElementClickable(registerPageElements.registerButtonForm)
                .click();
    }

    /**
     * Verifikoni nëse regjistrimi është i suksesshëm
     */
    public boolean isRegistrationSuccessful(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(registerPageElements.logOutLink)
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Flow i plotë: plotëso formën dhe regjistrohu
     */
    public void registerUser(String firstName, String lastName, String email, String password){
        setFirstName(firstName);
        setLastName(lastName);
        setEmailExact(email);
        setPassword(password);
        setConfirmPassword(password);
        clickRegisterButtonForm();
    }

    /**
     * Verifikoni mesazhin e regjistrimit
     */
    public String getRegistrationMessage(){
        try {
            return basePageObject
                    .getWaitUtils()
                    .waitForElementVisible(registerPageElements.logOutLink)
                    .getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Legacy method për backward compatibility
     */
    public boolean checkRegister(){
        return isRegistrationSuccessful();
    }
}
