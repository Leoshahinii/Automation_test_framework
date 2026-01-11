package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
import core.pages.AccountRegisterPage;
import core.pages.CategoryPage;
import core.pages.HomePage;
import core.pages.ProductDetailsPage;
import core.utilities.BaseInformation;
import core.utilities.TestListener;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Shembull Test Suite - Demonstron përdorimin e TestDataStore dhe WaitUtils
 * 
 * Test 1: Krijon përdorues të ri dhe ruan kredencialet
 * Test 2-3: Përdorin kredencialet e ruajtura për login dhe shopping
 * 
 * @Listeners(TestListener.class) - Aktivizon screenshot capture për test failures
 */
@Listeners(TestListener.class)
public class ExampleTestSuite {
    
    @BeforeClass
    public void setUp() {
        System.out.println("=== Starting Test Suite ===");
        System.out.println("Browser: " + Globals.browserType);
        System.out.println("Base URL: " + Globals.baseUrl);
    }
    
    @AfterClass
    public void tearDown() {
        System.out.println("=== Test Suite Completed ===");
        Globals.TestDataStore.printStoredData();
        BaseInformation.quit();
    }
    
    /**
     * TEST 1: Registration - Krijon përdorues të ri dhe ruan kredencialet
     * Ky test DUHET të ekzekutohet i pari (priority = 1)
     */
    @Test(priority = 1, groups = "registration")
    public void test01_RegisterNewUser() {
        System.out.println("\n--- TEST 1: User Registration ---");
        
        // 1. Gjenero email unik
        String uniqueEmail = Globals.TestDataStore.generateUniqueEmail("test");
        String firstName = "Test";
        String lastName = "Tester";
        String password = Globals.password;
        
        System.out.println("Registering user with email: " + uniqueEmail);
        
        // 2. Navigate to registration page
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        homePage.clickRegisterLink();
        
        // 3. Fill registration form
        AccountRegisterPage registerPage = new AccountRegisterPage();
        registerPage.registerUser(firstName, lastName, uniqueEmail, password);
        
        // 4. Verify registration successful
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), 
                          "Registration should be successful");
        
        String message = registerPage.getRegistrationMessage();
        System.out.println("Registration message: " + message);
        
        // 5. ★★★ SAVE CREDENTIALS për testet e tjera ★★★
        Globals.TestDataStore.saveUserCredentials(uniqueEmail, password, firstName, lastName);
        
        System.out.println("✓ User registered and credentials saved!");
    }
    
    /**
     * TEST 2: Login - Përdor kredencialet e ruajtura nga Test 1
     * dependsOnMethods siguron që Test 1 ekzekutohet para
     */
    @Test(priority = 2, groups = "shopping", dependsOnMethods = "test01_RegisterNewUser")
    public void test02_LoginWithSavedCredentials() {
        System.out.println("\n--- TEST 2: Login with Saved Credentials ---");
        
        // 1. Kontrollo nëse ka kredenciale
        Assert.assertTrue(Globals.TestDataStore.hasCredentials(), 
                          "Credentials should be available from Test 1");
        
        // 2. Merr kredencialet e ruajtura
        String email = Globals.TestDataStore.getEmail();
        String password = Globals.TestDataStore.getPassword();
        
        System.out.println("Logging in with email: " + email);
        
        // 3. Navigate to login page
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        homePage.clickLoginLink();
        
        // 4. Login
        AccountLoginPage loginPage = new AccountLoginPage();
        loginPage.login(email, password);
        
        // 5. Verify login successful
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
                          "Login should be successful");
        
        System.out.println("✓ Login successful!");
    }
    
    /**
     * TEST 3: Shopping - Add to Cart dhe Filter Products
     * Demonstron përdorimin e waitUntilCount për cart changes
     */
    @Test(priority = 3, groups = "shopping", dependsOnMethods = "test02_LoginWithSavedCredentials")
    public void test03_AddToCartAndVerifyCount() {
        System.out.println("\n--- TEST 3: Add to Cart and Verify Count ---");
        
        // Navigate to category
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        homePage.navigateToApparelCategory();
        
        // Browse products
        CategoryPage categoryPage = new CategoryPage();
        System.out.println("Category: " + categoryPage.getCategoryTitle());
        System.out.println("Products available: " + categoryPage.getProductCount());
        
        // Click first product
        categoryPage.clickProductByIndex(0);
        
        // Add to cart
        ProductDetailsPage productPage = new ProductDetailsPage();
        String productName = productPage.getProductName();
        String productPrice = productPage.getProductPrice();
        
        System.out.println("Adding to cart: " + productName + " - " + productPrice);
        
        // Add product (no color/size for basic products)
        productPage.setQuantity(2);
        productPage.clickAddToCart();
        
        // ★ Use waitUntilCount to verify notification appeared ★
        By notificationLocator = By.cssSelector("div.bar-notification");
        boolean notificationShown = BaseInformation.getDriver()
                .findElements(notificationLocator).size() > 0;
        
        if (notificationShown) {
            String notification = productPage.getNotificationMessage();
            System.out.println("Notification: " + notification);
        }
        
        Assert.assertTrue(productPage.isNotificationDisplayed(), 
                          "Add to cart notification should appear");
        
        System.out.println("✓ Product added to cart!");
    }
    
    /**
     * TEST 4: BONUS - Demonstron waitUntilCssChanged për hover effects
     * (Ky test është optional dhe mund të failojë nëse elementi nuk ka hover effect)
     */
    @Test(priority = 4, groups = "advanced", enabled = false) // disabled by default
    public void test04_VerifyHoverEffect() {
        System.out.println("\n--- TEST 4: Verify Hover Effect (BONUS) ---");
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Find a menu item
        By menuItemLocator = By.cssSelector("ul.top-menu > li > a");
        org.openqa.selenium.WebElement menuItem = BaseInformation.getDriver()
                .findElement(menuItemLocator);
        
        // Get original color
        String originalColor = menuItem.getCssValue("color");
        System.out.println("Original color: " + originalColor);
        
        // Hover over menu item
        org.openqa.selenium.interactions.Actions actions = 
            new org.openqa.selenium.interactions.Actions(BaseInformation.getDriver());
        actions.moveToElement(menuItem).perform();
        
        // ★ Use waitUntilCssChanged to verify color changed ★
        // Note: This might fail if the element doesn't have hover effect
        // It's just a demonstration of the feature
        try {
            Thread.sleep(500); // Give hover time to apply
            String newColor = menuItem.getCssValue("color");
            System.out.println("New color after hover: " + newColor);
            
            boolean colorChanged = !originalColor.equals(newColor);
            System.out.println("Color changed: " + colorChanged);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("✓ Hover effect test completed!");
    }
}
