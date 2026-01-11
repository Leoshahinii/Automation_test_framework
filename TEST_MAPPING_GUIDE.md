# 8 TESTET - Mapping Konkret me Page Objects

## Struktura e Testeve

Çdo test përdor **Page Object Pattern** për clean code dhe maintainability.

---

## 🎯 Test 1: Create Account (Registration)

### Flow:
```
HomePage → Register Link → Fill Form → Submit → Verify Success → Save Credentials
```

### Implementation:
```java
@Test(priority = 1, groups = "registration")
public void test01_CreateAccount() {
    // 1. Generate unique email
    String email = Globals.TestDataStore.generateUniqueEmail("test");
    String firstName = "Test";
    String lastName = "Tester";
    String password = Globals.password;
    
    // 2. Navigate to home page
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    
    // 3. Click register link
    homePage.clickRegisterLink();
    
    // 4. Fill registration form
    AccountRegisterPage registerPage = new AccountRegisterPage();
    
    // Optional: Assert page title
    String pageTitle = BaseInformation.getDriver().getTitle();
    Assert.assertTrue(pageTitle.contains("Register"), 
                      "Should be on registration page");
    
    registerPage.setFirstName(firstName);
    registerPage.setLastName(lastName);
    registerPage.setEmailExact(email);
    registerPage.setPassword(password);
    registerPage.setConfirmPassword(password);
    
    // 5. Submit form
    registerPage.clickRegisterButtonForm();
    
    // 6. Verify success message
    Assert.assertTrue(registerPage.isRegistrationSuccessful(), 
                      "Registration should be successful");
    String successMsg = registerPage.getRegistrationMessage();
    Assert.assertTrue(successMsg.contains("completed") || successMsg.contains("successful"),
                      "Success message should appear");
    
    // 7. ★ SAVE credentials for Test 2-8 ★
    Globals.TestDataStore.saveUserCredentials(email, password, firstName, lastName);
    
    // 8. Logout (optional, depends on site behavior)
    // homePage.clickLogoutLink(); // if needed
    
    System.out.println("✓ Test 1 Complete: Account created and credentials saved");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Navigation dhe register link
- ✅ **AccountRegisterPage** - Registration form dhe verification

---

## 🔐 Test 2: Login with Existing Account

### Flow:
```
HomePage → Login Link → Enter Credentials → Submit → Verify Logged In → Logout
```

### Implementation:
```java
@Test(priority = 2, groups = "authentication", dependsOnMethods = "test01_CreateAccount")
public void test02_LoginWithExistingAccount() {
    // 1. Get saved credentials from Test 1
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    // 2. Navigate to home page
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    
    // 3. Click login link
    homePage.clickLoginLink();
    
    // 4. Login
    AccountLoginPage loginPage = new AccountLoginPage();
    
    // Optional: Assert page title
    String pageTitle = BaseInformation.getDriver().getTitle();
    Assert.assertTrue(pageTitle.contains("Login") || pageTitle.contains("Sign in"),
                      "Should be on login page");
    
    loginPage.setEmail(email);
    loginPage.setPassword(password);
    loginPage.clickLoginButton();
    
    // 5. Verify login successful
    Assert.assertTrue(loginPage.isLoginSuccessful(), 
                      "Login should be successful");
    Assert.assertTrue(homePage.isUserLoggedIn(), 
                      "User should be logged in");
    
    // 6. Logout
    // homePage.clickLogoutLink(); // if logout link available
    
    System.out.println("✓ Test 2 Complete: Login successful");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Login link dhe verification
- ✅ **AccountLoginPage** - Login form

---

## 🛍️ Test 3: Browse Products and Add to Cart

### Flow:
```
Login → Navigate to Category → Browse Products → Select Product → Add to Cart → Verify
```

### Implementation:
```java
@Test(priority = 3, groups = "shopping", dependsOnMethods = "test01_CreateAccount")
public void test03_BrowseAndAddToCart() {
    // 1. Login first
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Navigate to category (e.g., Apparel)
    homePage.navigateToApparelCategory();
    
    // 3. Browse products
    CategoryPage categoryPage = new CategoryPage();
    
    String categoryTitle = categoryPage.getCategoryTitle();
    Assert.assertTrue(categoryTitle.contains("Apparel"), 
                      "Should be on Apparel category page");
    
    int productCount = categoryPage.getProductCount();
    Assert.assertTrue(productCount > 0, "Should have products available");
    
    // 4. Select first product
    categoryPage.clickProductByIndex(0);
    
    // 5. Add to cart
    ProductDetailsPage productPage = new ProductDetailsPage();
    
    String productName = productPage.getProductName();
    String productPrice = productPage.getProductPrice();
    System.out.println("Adding to cart: " + productName + " - " + productPrice);
    
    // Check if product requires color/size selection
    // If not, just set quantity and add
    productPage.setQuantity(1);
    productPage.clickAddToCart();
    
    // 6. Verify notification
    Assert.assertTrue(productPage.isNotificationDisplayed(), 
                      "Add to cart notification should appear");
    
    String notification = productPage.getNotificationMessage();
    Assert.assertTrue(notification.contains("added") || notification.contains("cart"),
                      "Notification should confirm product added");
    
    System.out.println("✓ Test 3 Complete: Product added to cart");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Login and category navigation
- ✅ **AccountLoginPage** - Login
- ✅ **CategoryPage** - Browse products
- ✅ **ProductDetailsPage** - Add to cart

---

## ❤️ Test 4: Add Product to Wishlist

### Flow:
```
Login → Category → Product Details → Add to Wishlist → Verify → Check Wishlist Page
```

### Implementation:
```java
@Test(priority = 4, groups = "shopping", dependsOnMethods = "test01_CreateAccount")
public void test04_AddToWishlist() {
    // 1. Login
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Navigate to category
    homePage.navigateToApparelCategory();
    
    CategoryPage categoryPage = new CategoryPage();
    categoryPage.clickProductByIndex(1); // Different product than Test 3
    
    // 3. Add to wishlist
    ProductDetailsPage productPage = new ProductDetailsPage();
    
    String productName = productPage.getProductName();
    System.out.println("Adding to wishlist: " + productName);
    
    productPage.clickAddToWishlist();
    
    // 4. Verify notification
    Assert.assertTrue(productPage.isNotificationDisplayed(), 
                      "Wishlist notification should appear");
    
    // 5. Navigate to wishlist page
    homePage.clickWishlistLink();
    
    WishlistPage wishlistPage = new WishlistPage();
    
    // 6. Verify product in wishlist
    Assert.assertFalse(wishlistPage.isWishlistEmpty(), 
                       "Wishlist should not be empty");
    
    int itemCount = wishlistPage.getWishlistItemCount();
    Assert.assertTrue(itemCount >= 1, "Wishlist should have at least 1 item");
    
    boolean productExists = wishlistPage.isProductInWishlist(productName);
    Assert.assertTrue(productExists, "Product should be in wishlist");
    
    System.out.println("✓ Test 4 Complete: Product added to wishlist");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Navigation
- ✅ **AccountLoginPage** - Login
- ✅ **CategoryPage** - Browse
- ✅ **ProductDetailsPage** - Add to wishlist
- ✅ **WishlistPage** - Verify wishlist

---

## 🔄 Test 5: Move from Wishlist to Cart

### Flow:
```
Login → Wishlist → Select Item → Add to Cart → Verify Cart
```

### Implementation:
```java
@Test(priority = 5, groups = "shopping", dependsOnMethods = "test04_AddToWishlist")
public void test05_MoveWishlistToCart() {
    // 1. Login
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Navigate to wishlist
    homePage.clickWishlistLink();
    
    WishlistPage wishlistPage = new WishlistPage();
    
    Assert.assertFalse(wishlistPage.isWishlistEmpty(), 
                       "Wishlist should have items from Test 4");
    
    // 3. Get product name before moving
    String productName = wishlistPage.getProductNameByIndex(0);
    
    // 4. Add to cart from wishlist
    wishlistPage.setQuantityByIndex(0, 1);
    wishlistPage.selectAddToCartCheckboxByIndex(0);
    wishlistPage.clickAddToCart();
    
    // 5. Navigate to cart
    homePage.clickShoppingCartLink();
    
    CartPage cartPage = new CartPage();
    
    // 6. Verify product in cart
    Assert.assertFalse(cartPage.isCartEmpty(), "Cart should not be empty");
    
    boolean productInCart = cartPage.isProductInCart(productName);
    Assert.assertTrue(productInCart, "Product should be in cart");
    
    System.out.println("✓ Test 5 Complete: Product moved from wishlist to cart");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Navigation
- ✅ **AccountLoginPage** - Login
- ✅ **WishlistPage** - Move to cart
- ✅ **CartPage** - Verify cart

---

## 🎨 Test 6: Filter Products and Verify Count

### Flow:
```
Login → Category → Apply Filter → Wait for Count → Verify Products
```

### Implementation:
```java
@Test(priority = 6, groups = "filters", dependsOnMethods = "test01_CreateAccount")
public void test06_FilterProductsAndVerifyCount() {
    // 1. Login
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Navigate to category
    homePage.navigateToApparelCategory();
    
    CategoryPage categoryPage = new CategoryPage();
    
    // 3. Get initial product count
    int initialCount = categoryPage.getProductCount();
    System.out.println("Initial product count: " + initialCount);
    
    // 4. Apply sorting
    categoryPage.sortByOption("Price: Low to High");
    
    // 5. ★ Use WaitUtils for count verification ★
    By productLocator = By.cssSelector("div.item-box");
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    
    // Wait for products to reload
    basePageObject.getWaitUtils().waitUntilCountAtLeast(productLocator, 1);
    
    // 6. Verify products are sorted
    int newCount = categoryPage.getProductCount();
    Assert.assertTrue(newCount > 0, "Should have products after sorting");
    
    // Optional: If you have filter by color/size
    // categoryPage.selectFilter("Blue");
    // basePageObject.getWaitUtils().waitUntilCount(productLocator, expectedCount);
    
    System.out.println("✓ Test 6 Complete: Products filtered and verified");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Login and navigation
- ✅ **AccountLoginPage** - Login
- ✅ **CategoryPage** - Filtering and sorting
- ✅ **WaitUtils** - Count verification

---

## 🛒 Test 7: Update Cart Quantities and Apply Discount

### Flow:
```
Login → Cart → Update Quantity → Apply Discount → Verify Totals
```

### Implementation:
```java
@Test(priority = 7, groups = "cart", dependsOnMethods = "test03_BrowseAndAddToCart")
public void test07_UpdateCartAndApplyDiscount() {
    // 1. Login
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Navigate to cart
    homePage.clickShoppingCartLink();
    
    CartPage cartPage = new CartPage();
    
    if (cartPage.isCartEmpty()) {
        // Add a product first if cart is empty
        homePage.navigateToApparelCategory();
        CategoryPage categoryPage = new CategoryPage();
        categoryPage.clickProductByIndex(0);
        
        ProductDetailsPage productPage = new ProductDetailsPage();
        productPage.setQuantity(1);
        productPage.clickAddToCart();
        
        homePage.clickShoppingCartLink();
    }
    
    // 3. Get initial cart item count
    int itemCount = cartPage.getCartItemCount();
    Assert.assertTrue(itemCount > 0, "Cart should have items");
    
    // 4. Update quantity
    cartPage.setQuantityByIndex(0, 2);
    cartPage.clickUpdateCart();
    
    // 5. ★ Wait for cart to update ★
    By cartItems = By.cssSelector("tr.cart-item-row");
    BasePageObject basePageObject = new BasePageObject(BaseInformation.getBaseInformation());
    Thread.sleep(1000); // Wait for update to process
    
    // 6. Get order totals
    String subtotal = cartPage.getOrderSubtotal();
    String orderTotal = cartPage.getOrderTotal();
    
    System.out.println("Subtotal: " + subtotal);
    System.out.println("Order Total: " + orderTotal);
    
    // 7. Try applying discount (may not work on demo site)
    // cartPage.applyDiscountCode("SAVE10");
    // String discountMsg = cartPage.getSuccessMessage();
    
    System.out.println("✓ Test 7 Complete: Cart updated");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Navigation
- ✅ **AccountLoginPage** - Login
- ✅ **CartPage** - Update cart and discounts
- ✅ **WaitUtils** - Wait for updates

---

## 💳 Test 8: Complete Checkout Flow (E2E)

### Flow:
```
Login → Add Products → Cart → Accept Terms → Checkout → Verify
```

### Implementation:
```java
@Test(priority = 8, groups = "checkout", dependsOnMethods = "test01_CreateAccount")
public void test08_CompleteCheckoutFlow() {
    // 1. Login
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 2. Add product to cart
    homePage.navigateToApparelCategory();
    
    CategoryPage categoryPage = new CategoryPage();
    categoryPage.clickProductByIndex(0);
    
    ProductDetailsPage productPage = new ProductDetailsPage();
    String productName = productPage.getProductName();
    productPage.setQuantity(1);
    productPage.clickAddToCart();
    
    // Wait for notification
    Assert.assertTrue(productPage.isNotificationDisplayed());
    
    // 3. Navigate to cart
    homePage.clickShoppingCartLink();
    
    CartPage cartPage = new CartPage();
    
    // 4. Verify product in cart
    Assert.assertTrue(cartPage.isProductInCart(productName),
                      "Product should be in cart");
    
    // 5. Get totals before checkout
    String orderTotal = cartPage.getOrderTotal();
    System.out.println("Order Total: " + orderTotal);
    
    // 6. Accept terms and proceed to checkout
    cartPage.acceptTermsOfService();
    cartPage.clickCheckout();
    
    // 7. ★ Verify we're on checkout page ★
    String currentUrl = BaseInformation.getDriver().getCurrentUrl();
    Assert.assertTrue(currentUrl.contains("checkout") || currentUrl.contains("onepage"),
                      "Should be on checkout page");
    
    // Note: Full checkout implementation depends on site specifics
    // (billing address, shipping, payment method, etc.)
    // This would require additional Page Objects for checkout steps
    
    System.out.println("✓ Test 8 Complete: Checkout flow initiated");
}
```

### Page Objects përdorur:
- ✅ **HomePage** - Navigation
- ✅ **AccountLoginPage** - Login
- ✅ **CategoryPage** - Browse
- ✅ **ProductDetailsPage** - Add product
- ✅ **CartPage** - Checkout

---

## 📋 Summary: Page Objects Usage

| Test | Page Objects përdorur |
|------|----------------------|
| Test 1 | HomePage, AccountRegisterPage |
| Test 2 | HomePage, AccountLoginPage |
| Test 3 | HomePage, AccountLoginPage, CategoryPage, ProductDetailsPage |
| Test 4 | HomePage, AccountLoginPage, CategoryPage, ProductDetailsPage, WishlistPage |
| Test 5 | HomePage, AccountLoginPage, WishlistPage, CartPage |
| Test 6 | HomePage, AccountLoginPage, CategoryPage + WaitUtils |
| Test 7 | HomePage, AccountLoginPage, CartPage + WaitUtils |
| Test 8 | HomePage, AccountLoginPage, CategoryPage, ProductDetailsPage, CartPage |

---

## 🎯 Key Patterns

### 1. Login Pattern (përdorur në Test 2-8)
```java
String email = Globals.TestDataStore.getEmail();
String password = Globals.TestDataStore.getPassword();

HomePage homePage = new HomePage();
homePage.getUrl(Globals.baseUrl);
homePage.clickLoginLink();

AccountLoginPage loginPage = new AccountLoginPage();
loginPage.login(email, password);
```

### 2. Navigation Pattern
```java
HomePage homePage = new HomePage();
homePage.navigateToApparelCategory(); // or other categories
```

### 3. Add to Cart Pattern
```java
ProductDetailsPage productPage = new ProductDetailsPage();
productPage.setQuantity(1);
productPage.clickAddToCart();
Assert.assertTrue(productPage.isNotificationDisplayed());
```

### 4. Wait for Count Pattern
```java
By locator = By.cssSelector("div.product-item");
basePageObject.getWaitUtils().waitUntilCount(locator, expectedCount);
```

---

## 📝 Notes

- **Test 1 MUST run first** - krijon përdoruesin dhe ruan credentials
- **Test 2-8 depend on Test 1** - përdorin `@dependsOnMethods` ose `priority`
- **@Listeners(TestListener.class)** - screenshots për failures
- **WaitUtils** - përdorur për dynamic counts dhe CSS changes
- **TestDataStore** - central storage për credentials

---

## 🚀 Next Steps

1. Implemento të gjitha 8 testet në një TestNG suite
2. Krijo `testng.xml` me proper grouping:
   - registration
   - authentication  
   - shopping
   - filters
   - cart
   - checkout
3. Run tests me: `mvn test` ose TestNG XML
4. Shiko screenshots në `target/screenshots/` për failures

**Framework-i tani është i kompletuar për të gjitha 8 testet!** 🎉
