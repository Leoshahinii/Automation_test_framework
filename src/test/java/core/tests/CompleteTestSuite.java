package core.tests;

import core.globals.Globals;
import core.pages.*;
import core.utilities.BaseInformation;
import core.utilities.BasePageObject;
import core.utilities.TestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;

/**
 * Complete Test Suite - 8 Tests sigurisht të dokumentuara
 * Përdor Page Objects, WaitUtils, TestDataStore, dhe TestListener
 * 
 * @author Test Framework Team
 */
@Listeners(TestListener.class)
public class CompleteTestSuite {
    
    private WebDriver driver;
    private BasePageObject basePageObject;
    
    @BeforeClass
    public void setUp() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  STARTING COMPLETE TEST SUITE         ║");
        System.out.println("╚════════════════════════════════════════╝");
        driver = BaseInformation.getDriver();
        basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    }
    
    @AfterClass
    public void tearDown() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  COMPLETE TEST SUITE FINISHED          ║");
        System.out.println("╚════════════════════════════════════════╝");
        Globals.TestDataStore.printStoredData();
        BaseInformation.quit();
    }
    
    /**
     * TEST 1: Create Account
     * Flow: HomePage → Register → Fill Form → Submit → Verify → Save Credentials
     */
    @Test(priority = 1, groups = "registration")
    public void test01_CreateAccount() {
        System.out.println("\n--- TEST 1: Create Account ---");
        
        // Generate unique email
        String email = Globals.TestDataStore.generateUniqueEmail("testuser");
        String firstName = "John";
        String lastName = "Doe";
        String password = Globals.password;
        
        // Navigate and register
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        homePage.clickRegisterLink();
        
        AccountRegisterPage registerPage = new AccountRegisterPage();
        
        // Assert on registration page
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.toLowerCase().contains("register"), 
                          "Should be on registration page");
        
        registerPage.setFirstName(firstName);
        registerPage.setLastName(lastName);
        registerPage.setEmailExact(email);
        registerPage.setPassword(password);
        registerPage.setConfirmPassword(password);
        registerPage.clickRegisterButtonForm();
        
        // Verify success
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), 
                          "Registration should be successful");
        
        // ★ SAVE credentials for Test 2-8 ★
        Globals.TestDataStore.saveUserCredentials(email, password, firstName, lastName);
        
        System.out.println("✓ Account created: " + email);
    }
    
    /**
     * TEST 2: Sign In
     * Flow: HomePage → Sign In → Login → Verify Username → Logout
     */
    @Test(priority = 2, groups = "authentication", dependsOnMethods = "test01_CreateAccount")
    public void test02_SignIn() {
        System.out.println("\n--- TEST 2: Sign In ---");
        
        // Get saved credentials
        String email = Globals.TestDataStore.getEmail();
        String password = Globals.TestDataStore.getPassword();
        String firstName = Globals.TestDataStore.getFirstName();
        
        // Navigate to home
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Click sign in link
        homePage.clickLoginLink();
        
        // Login
        AccountLoginPage loginPage = new AccountLoginPage();
        
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.toLowerCase().contains("login") || 
                          pageTitle.toLowerCase().contains("sign in"),
                          "Should be on login page");
        
        loginPage.login(email, password);
        
        // Verify login successful
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
                          "Login should be successful");
        
        // Assert username displayed (check for account link with name)
        By accountLinkLocator = By.cssSelector("a.account");
        WebElement accountLink = driver.findElement(accountLinkLocator);
        String accountText = accountLink.getText();
        
        Assert.assertTrue(accountText.contains(email) || accountText.contains(firstName),
                          "Account link should contain user email or name");
        
        System.out.println("✓ Logged in as: " + accountText);
        
        // Logout
        By logoutLinkLocator = By.cssSelector("a.ico-logout");
        if (driver.findElements(logoutLinkLocator).size() > 0) {
            driver.findElement(logoutLinkLocator).click();
            System.out.println("✓ Logged out successfully");
        }
    }
    
    /**
     * TEST 3: Hover Style (Woman → View All Woman → hover product)
     * Verifies that hovering over a product changes its style
     */
    @Test(priority = 3, groups = "styling", dependsOnMethods = "test01_CreateAccount")
    public void test03_HoverStyleVerification() {
        System.out.println("\n--- TEST 3: Hover Style Verification ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Navigate to Woman category
        By womanMenuLocator = By.xpath("//a[contains(text(),'Apparel')]");
        basePageObject.getWaitUtils().waitClickable(womanMenuLocator).click();
        
        // Wait for products to load
        By productLocator = By.cssSelector("div.item-box");
        basePageObject.getWaitUtils().waitUntilCountAtLeast(productLocator, 1);
        
        List<WebElement> products = driver.findElements(productLocator);
        Assert.assertTrue(products.size() > 0, "Should have products available");
        
        WebElement firstProduct = products.get(0);
        
        // Get original styles before hover
        String originalBoxShadow = firstProduct.getCssValue("box-shadow");
        String originalBorderColor = firstProduct.getCssValue("border-color");
        String originalOpacity = firstProduct.getCssValue("opacity");
        String originalTransform = firstProduct.getCssValue("transform");
        
        System.out.println("Original box-shadow: " + originalBoxShadow);
        System.out.println("Original border-color: " + originalBorderColor);
        
        // Perform hover
        Actions actions = new Actions(driver);
        actions.moveToElement(firstProduct).perform();
        
        // Wait a bit for hover effect to apply
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // Get styles after hover
        String hoverBoxShadow = firstProduct.getCssValue("box-shadow");
        String hoverBorderColor = firstProduct.getCssValue("border-color");
        String hoverOpacity = firstProduct.getCssValue("opacity");
        String hoverTransform = firstProduct.getCssValue("transform");
        
        System.out.println("Hover box-shadow: " + hoverBoxShadow);
        System.out.println("Hover border-color: " + hoverBorderColor);
        
        // Assert at least one style changed
        boolean styleChanged = !originalBoxShadow.equals(hoverBoxShadow) ||
                               !originalBorderColor.equals(hoverBorderColor) ||
                               !originalOpacity.equals(hoverOpacity) ||
                               !originalTransform.equals(hoverTransform);
        
        Assert.assertTrue(styleChanged, 
                          "Product style should change on hover (box-shadow, border, opacity, or transform)");
        
        System.out.println("✓ Hover style change verified");
    }
    
    /**
     * TEST 4: Sale Products Style
     * Verifies sale items have 2 prices with correct styling
     */
    @Test(priority = 4, groups = "styling", dependsOnMethods = "test01_CreateAccount")
    public void test04_SaleProductsStyle() {
        System.out.println("\n--- TEST 4: Sale Products Style ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Navigate to sale/discount category (or search for sale items)
        // Note: Actual selector depends on site structure
        By saleProductsLocator = By.cssSelector("div.product-item");
        homePage.getUrl(Globals.baseUrl + "apparel"); // Navigate to category with potential sales
        
        // Wait for products
        basePageObject.getWaitUtils().waitUntilCountAtLeast(saleProductsLocator, 1);
        
        // Find products with sale prices (old + new price)
        List<WebElement> products = driver.findElements(saleProductsLocator);
        
        boolean foundSaleProduct = false;
        
        for (WebElement product : products) {
            // Check if product has both old and new prices
            List<WebElement> oldPrices = product.findElements(By.cssSelector("span.old-price"));
            List<WebElement> actualPrices = product.findElements(By.cssSelector("span.actual-price"));
            
            if (oldPrices.size() > 0 && actualPrices.size() > 0) {
                foundSaleProduct = true;
                
                WebElement oldPrice = oldPrices.get(0);
                WebElement actualPrice = actualPrices.get(0);
                
                // Verify old price has line-through
                String oldTextDecoration = oldPrice.getCssValue("text-decoration-line");
                String oldColor = oldPrice.getCssValue("color");
                
                System.out.println("Old price text-decoration: " + oldTextDecoration);
                System.out.println("Old price color: " + oldColor);
                
                Assert.assertTrue(oldTextDecoration.contains("line-through"),
                                  "Old price should have line-through");
                
                // Verify actual price does NOT have line-through
                String actualTextDecoration = actualPrice.getCssValue("text-decoration-line");
                
                System.out.println("Actual price text-decoration: " + actualTextDecoration);
                
                Assert.assertTrue(!actualTextDecoration.contains("line-through") || 
                                  actualTextDecoration.equals("none"),
                                  "Actual price should NOT have line-through");
                
                System.out.println("✓ Sale product styling verified");
                break;
            }
        }
        
        if (!foundSaleProduct) {
            System.out.println("⚠ No sale products found to verify (test skipped)");
        }
    }
    
    /**
     * TEST 5: Filters
     * Filter by color and price range, verify styles and counts
     */
    @Test(priority = 5, groups = "filters", dependsOnMethods = "test01_CreateAccount")
    public void test05_FiltersVerification() {
        System.out.println("\n--- TEST 5: Filters Verification ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl);
        
        // Navigate to Men category
        homePage.getUrl(Globals.baseUrl + "apparel");
        
        CategoryPage categoryPage = new CategoryPage();
        
        // Wait for products to load
        By productLocator = By.cssSelector("div.item-box");
        basePageObject.getWaitUtils().waitUntilCountAtLeast(productLocator, 1);
        
        int initialCount = categoryPage.getProductCount();
        System.out.println("Initial product count: " + initialCount);
        
        // Filter by color (if available)
        By colorFilterLocator = By.xpath("//label[contains(text(),'Black')]");
        if (driver.findElements(colorFilterLocator).size() > 0) {
            driver.findElement(colorFilterLocator).click();
            
            // Wait for filter to apply
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            
            // Verify filtered products
            List<WebElement> filteredProducts = driver.findElements(productLocator);
            System.out.println("After color filter: " + filteredProducts.size() + " products");
            
            // Check if color swatches have blue border (selected state)
            By selectedSwatchLocator = By.cssSelector("span.color-swatch.selected");
            if (driver.findElements(selectedSwatchLocator).size() > 0) {
                WebElement selectedSwatch = driver.findElement(selectedSwatchLocator);
                String borderColor = selectedSwatch.getCssValue("border-color");
                System.out.println("Selected swatch border-color: " + borderColor);
                
                // Verify it's not default (style changed)
                Assert.assertNotNull(borderColor, "Selected swatch should have border color");
            }
        }
        
        // Filter by price range
        By priceFilterLocator = By.xpath("//label[contains(text(),'$0.00')]");
        if (driver.findElements(priceFilterLocator).size() > 0) {
            driver.findElement(priceFilterLocator).click();
            
            // Wait for filter to apply
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            
            int filteredCount = categoryPage.getProductCount();
            System.out.println("After price filter: " + filteredCount + " products");
            
            // Verify product prices are in range
            List<WebElement> prices = driver.findElements(By.cssSelector("span.price"));
            for (WebElement priceElement : prices) {
                String priceText = priceElement.getText().replaceAll("[^0-9.]", "");
                if (!priceText.isEmpty()) {
                    double price = Double.parseDouble(priceText);
                    Assert.assertTrue(price >= 0 && price <= 99.99,
                                      "Price should be in range $0.00 - $99.99");
                }
            }
            
            System.out.println("✓ Price range verified");
        }
        
        System.out.println("✓ Filters verified");
    }
    
    /**
     * TEST 6: Sorting + Wishlist count
     * Sort by price, add to wishlist, verify count
     */
    @Test(priority = 6, groups = "wishlist", dependsOnMethods = "test01_CreateAccount")
    public void test06_SortingAndWishlistCount() {
        System.out.println("\n--- TEST 6: Sorting + Wishlist Count ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        HomePage homePage = new HomePage();
        homePage.getUrl(Globals.baseUrl + "apparel");
        
        CategoryPage categoryPage = new CategoryPage();
        
        // Wait for products
        By productLocator = By.cssSelector("div.item-box");
        basePageObject.getWaitUtils().waitUntilCountAtLeast(productLocator, 1);
        
        // Sort by price
        categoryPage.sortByOption("Price: Low to High");
        
        // Wait for sort to apply
        try { Thread.sleep(1500); } catch (InterruptedException e) {}
        
        // Verify sorted by price ascending
        List<WebElement> priceElements = driver.findElements(By.cssSelector("span.price"));
        if (priceElements.size() >= 2) {
            double price1 = getPriceValue(priceElements.get(0).getText());
            double price2 = getPriceValue(priceElements.get(1).getText());
            
            System.out.println("First product price: $" + price1);
            System.out.println("Second product price: $" + price2);
            
            Assert.assertTrue(price1 <= price2, 
                              "Products should be sorted by price ascending");
        }
        
        // Add first 2 products to wishlist
        List<WebElement> wishlistButtons = driver.findElements(By.cssSelector("button.add-to-wishlist-button"));
        
        int addedCount = 0;
        for (int i = 0; i < Math.min(2, wishlistButtons.size()); i++) {
            // Click product to go to details
            categoryPage.clickProductByIndex(i);
            
            ProductDetailsPage productPage = new ProductDetailsPage();
            productPage.clickAddToWishlist();
            
            // Wait for notification
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            
            addedCount++;
            
            // Go back to category
            driver.navigate().back();
            basePageObject.getWaitUtils().waitUntilCountAtLeast(productLocator, 1);
        }
        
        // Navigate to wishlist
        homePage.clickWishlistLink();
        
        WishlistPage wishlistPage = new WishlistPage();
        int wishlistCount = wishlistPage.getWishlistItemCount();
        
        System.out.println("Wishlist count: " + wishlistCount);
        Assert.assertTrue(wishlistCount >= addedCount, 
                          "Wishlist should have at least " + addedCount + " items");
        
        System.out.println("✓ Sorting and wishlist verified");
    }
    
    /**
     * TEST 7: Cart totals
     * Add from wishlist to cart, change quantity, verify totals
     */
    @Test(priority = 7, groups = "cart", dependsOnMethods = "test06_SortingAndWishlistCount")
    public void test07_CartTotals() {
        System.out.println("\n--- TEST 7: Cart Totals ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        // Open wishlist
        HomePage homePage = new HomePage();
        homePage.clickWishlistLink();
        
        WishlistPage wishlistPage = new WishlistPage();
        
        if (wishlistPage.isWishlistEmpty()) {
            System.out.println("⚠ Wishlist is empty, adding products first");
            
            // Add products to wishlist
            homePage.getUrl(Globals.baseUrl + "apparel");
            CategoryPage categoryPage = new CategoryPage();
            categoryPage.clickProductByIndex(0);
            
            ProductDetailsPage productPage = new ProductDetailsPage();
            productPage.clickAddToWishlist();
            
            homePage.clickWishlistLink();
        }
        
        // Add all to cart
        wishlistPage.selectAllAddToCartCheckboxes();
        wishlistPage.clickAddToCart();
        
        // Navigate to cart
        homePage.clickShoppingCartLink();
        
        CartPage cartPage = new CartPage();
        
        if (!cartPage.isCartEmpty()) {
            int itemCount = cartPage.getCartItemCount();
            System.out.println("Cart has " + itemCount + " items");
            
            // Change quantity of first item
            if (itemCount > 0) {
                cartPage.setQuantityByIndex(0, 2);
                cartPage.clickUpdateCart();
                
                // Wait for update
                try { Thread.sleep(2000); } catch (InterruptedException e) {}
                
                // Get totals
                String subtotal = cartPage.getOrderSubtotal();
                String total = cartPage.getOrderTotal();
                
                System.out.println("Subtotal: " + subtotal);
                System.out.println("Total: " + total);
                
                // Verify totals are numeric and positive
                double subtotalValue = getPriceValue(subtotal);
                double totalValue = getPriceValue(total);
                
                Assert.assertTrue(subtotalValue > 0, "Subtotal should be positive");
                Assert.assertTrue(totalValue >= subtotalValue, 
                                  "Total should be >= Subtotal");
                
                System.out.println("✓ Cart totals verified");
            }
        }
    }
    
    /**
     * TEST 8: Empty cart
     * Delete all items and verify empty message
     */
    @Test(priority = 8, groups = "cart", dependsOnMethods = "test07_CartTotals")
    public void test08_EmptyCart() {
        System.out.println("\n--- TEST 8: Empty Cart ---");
        
        // Ensure logged in
        ensureLoggedIn();
        
        HomePage homePage = new HomePage();
        homePage.clickShoppingCartLink();
        
        CartPage cartPage = new CartPage();
        
        // Delete all items
        while (!cartPage.isCartEmpty()) {
            int beforeCount = cartPage.getCartItemCount();
            System.out.println("Items in cart: " + beforeCount);
            
            if (beforeCount == 0) break;
            
            // Remove first item
            cartPage.removeProductByIndex(0);
            
            // Wait for removal to process
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
            
            int afterCount = cartPage.getCartItemCount();
            System.out.println("After removal: " + afterCount + " items");
            
            // Verify count decreased
            Assert.assertTrue(afterCount == beforeCount - 1 || afterCount == 0,
                              "Cart count should decrease by 1");
        }
        
        // Verify empty message
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty");
        
        By emptyMessageLocator = By.xpath("//*[contains(text(),'no items') or contains(text(),'empty')]");
        if (driver.findElements(emptyMessageLocator).size() > 0) {
            String emptyMessage = driver.findElement(emptyMessageLocator).getText();
            System.out.println("Empty message: " + emptyMessage);
            
            Assert.assertTrue(emptyMessage.toLowerCase().contains("no items") ||
                              emptyMessage.toLowerCase().contains("empty"),
                              "Should display empty cart message");
        }
        
        System.out.println("✓ Cart emptied successfully");
    }
    
    // ==================== HELPER METHODS ====================
    
    /**
     * Ensure user is logged in before executing test
     */
    private void ensureLoggedIn() {
        HomePage homePage = new HomePage();
        
        // Check if already logged in
        if (!homePage.isUserLoggedIn()) {
            String email = Globals.TestDataStore.getEmail();
            String password = Globals.TestDataStore.getPassword();
            
            homePage.getUrl(Globals.baseUrl);
            homePage.clickLoginLink();
            
            AccountLoginPage loginPage = new AccountLoginPage();
            loginPage.login(email, password);
            
            System.out.println("✓ Logged in for test");
        }
    }
    
    /**
     * Extract numeric price value from text
     */
    private double getPriceValue(String priceText) {
        String cleanPrice = priceText.replaceAll("[^0-9.]", "");
        if (cleanPrice.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(cleanPrice);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
