# Udhëzues për WaitUtils dhe TestDataStore

## 📊 Përmbledhje e Ndryshimeve

### ✅ WaitUtils - Metoda të Reja
1. `waitVisible(By)` - Prit derisa element të jetë visible
2. `waitClickable(By)` - Prit derisa element të jetë clickable  
3. `waitUntilCssChanged()` - Prit derisa CSS property të ndryshojë (hover effects)
4. `waitUntilCount()` - Prit derisa numri i elementeve të jetë exact
5. `waitUntilCountAtLeast()` - Prit derisa të ketë minimum X elemente

### ✅ Globals.TestDataStore - Menaxhimi i Kredencialeve
- Email unik me timestamp për çdo run
- Ruajtja e kredencialeve nga Test 1
- Përdorimi i kredencialeve në Test 2-8

---

## 🔧 WaitUtils - Përdorimi i Metodave të Reja

### 1. waitVisible(By) - Element Visible
```java
// Prit derisa elementi të shfaqet në faqe
By productLocator = By.cssSelector("div.product-item");
WebElement product = waitUtils.waitVisible(productLocator);

// Me timeout custom (15 sekonda)
WebElement product = waitUtils.waitVisible(productLocator, 15);
```

**Kur të përdoret:**
- Pas redirect në faqe të re
- Pas AJAX load
- Kur elementi ngarkohet dinamikisht

---

### 2. waitClickable(By) - Element Clickable
```java
// Prit derisa butoni të jetë gati për klik
By addToCartBtn = By.cssSelector("button.add-to-cart");
WebElement button = waitUtils.waitClickable(addToCartBtn);
button.click();

// Me timeout custom (20 sekonda)
waitUtils.waitClickable(addToCartBtn, 20).click();
```

**Kur të përdoret:**
- Para se të klikosh në buttons/links
- Kur elementi është i fshehur nga overlay
- Pas animacioneve

---

### 3. waitUntilCssChanged() - CSS Property Changed (HOVER EFFECTS)
```java
// Scenario: Kontrollo nëse ngjyra ndryshon kur hover
WebElement menuItem = driver.findElement(By.cssSelector("a.menu-item"));

// Merr ngjyrën fillestare
String originalColor = menuItem.getCssValue("color");

// Bëj hover
Actions actions = new Actions(driver);
actions.moveToElement(menuItem).perform();

// Prit derisa ngjyra të ndryshojë
boolean colorChanged = waitUtils.waitUntilCssChanged(menuItem, "color", originalColor);
Assert.assertTrue(colorChanged, "Menu item color should change on hover");
```

**Use Cases:**
- ✅ Hover effects (color, background-color, border)
- ✅ Dropdown animations (height, opacity)
- ✅ Loading states (background-color changes)
- ✅ Active/selected states

**Shembull për Product Hover:**
```java
ProductDetailsPage productPage = new ProductDetailsPage();
WebElement productImage = driver.findElement(By.cssSelector("div.product-image"));

String originalOpacity = productImage.getCssValue("opacity");

// Hover mbi produkt
actions.moveToElement(productImage).perform();

// Prit derisa opacity të ndryshojë (fade effect)
waitUtils.waitUntilCssChanged(productImage, "opacity", originalOpacity);
```

---

### 4. waitUntilCount() - Exact Count (FILTER/CART CHANGES)
```java
// Scenario 1: Filter products - prit exact 5 produkte
By productItems = By.cssSelector("div.product-item");
categoryPage.applyFilter("Blue Color");

// Prit derisa të shfaqen exact 5 produkte
boolean hasCorrectCount = waitUtils.waitUntilCount(productItems, 5);
Assert.assertTrue(hasCorrectCount, "Should show exactly 5 blue products");

// Scenario 2: Cart items - prit exact 3 items pas shtimit
By cartItems = By.cssSelector("tr.cart-item-row");
cartPage.addProductToCart();
waitUtils.waitUntilCount(cartItems, 3); // Tani duhet të ketë 3 items

// Me timeout custom (10 sekonda)
waitUtils.waitUntilCount(cartItems, 3, 10);
```

**Use Cases:**
- ✅ Pas aplikimit të filterave (category page)
- ✅ Pas shtimit në cart (cart row count)
- ✅ Pas fshirjes së produkteve (count reduktohet)
- ✅ Pas search (result count)

**Shembull Kompleks - Filter Count:**
```java
CategoryPage categoryPage = new CategoryPage();
categoryPage.getUrl("https://demo.nopcommerce.com/apparel");

By productLocator = By.cssSelector("div.item-box");

// Para filterit - 10 produkte
int initialCount = driver.findElements(productLocator).size();
System.out.println("Initial count: " + initialCount);

// Apliko filter "Red"
categoryPage.selectColorFilter("Red");

// Prit derisa count të ndryshojë në 3
waitUtils.waitUntilCount(productLocator, 3);

// Verifiko
Assert.assertEquals(driver.findElements(productLocator).size(), 3);
```

---

### 5. waitUntilCountAtLeast() - Minimum Count
```java
// Prit të paktën 1 produkt (nuk di exact count)
By searchResults = By.cssSelector("div.search-result-item");
homePage.searchForProduct("laptop");

boolean hasResults = waitUtils.waitUntilCountAtLeast(searchResults, 1);
Assert.assertTrue(hasResults, "Search should return at least 1 result");
```

**Kur të përdoret:**
- Kur nuk di exact count
- Kontrollo nëse ka të paktën X elemente
- Search results validation

---

## 👤 TestDataStore - Menaxhimi i Kredencialeve

### Problemi që Zgjidh
❌ **PARA:** Test 2-8 dështonin sepse nuk kishin kredenciale për login  
✅ **TANI:** Test 1 krijon user dhe ruan kredencialet → Test 2-8 i përdorin

---

### Workflow i Plotë

#### Test 1: Registration (Krijon dhe Ruan)
```java
@Test(priority = 1)
public void testUserRegistration() {
    // 1. Gjenero email unik
    String uniqueEmail = Globals.TestDataStore.generateUniqueEmail("testuser");
    // Output: testuser+1736613845123@mailinator.com
    
    // 2. Përcakto të dhënat
    String firstName = "Agon";
    String lastName = "Hyseni";
    String password = Globals.password; // ose custom password
    
    // 3. Regjistro përdoruesin
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickRegisterLink();
    
    AccountRegisterPage registerPage = new AccountRegisterPage();
    registerPage.registerUser(firstName, lastName, uniqueEmail, password);
    
    // 4. Verifiko regjistrimin
    Assert.assertTrue(registerPage.isRegistrationSuccessful(), 
                      "Registration should be successful");
    
    // 5. ★★★ RUAN KREDENCIALET (KRITIKE!) ★★★
    Globals.TestDataStore.saveUserCredentials(uniqueEmail, password, firstName, lastName);
    
    // Optional: Printo për debugging
    Globals.TestDataStore.printStoredData();
}
```

#### Test 2-8: Login (Përdorin Kredencialet)
```java
@Test(priority = 2)
public void testLoginWithExistingUser() {
    // 1. ★★★ MERR KREDENCIALET NGA TEST 1 ★★★
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    // 2. Bëj login
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    
    // 3. Verifiko login
    Assert.assertTrue(loginPage.isLoginSuccessful(), 
                      "Login should be successful");
}

@Test(priority = 3)
public void testAddToWishlist() {
    // Përdor të njëjtat kredenciale
    if (!Globals.TestDataStore.hasCredentials()) {
        throw new IllegalStateException("Test 1 must run first!");
    }
    
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    // Login dhe vazhdo me test...
    // ...
}
```

---

### API e Plotë e TestDataStore

#### Gjenerimi i Email Unik
```java
// Email default: test+<timestamp>@mailinator.com
String email1 = Globals.TestDataStore.generateUniqueEmail();

// Email custom: testuser+<timestamp>@mailinator.com
String email2 = Globals.TestDataStore.generateUniqueEmail("testuser");

// Email me domain custom: admin+<timestamp>@example.com
String email3 = Globals.TestDataStore.generateUniqueEmail("admin@example.com");
```

#### Ruajtja e Kredencialeve
```java
// Me password custom
Globals.TestDataStore.saveUserCredentials(
    "user@example.com", 
    "customPassword123", 
    "John", 
    "Doe"
);

// Me password default nga Globals
Globals.TestDataStore.saveUserCredentials(
    "user@example.com", 
    "John", 
    "Doe"
);
```

#### Marrja e Kredencialeve
```java
String email = Globals.TestDataStore.getEmail();
String password = Globals.TestDataStore.getPassword();
String firstName = Globals.TestDataStore.getFirstName();
String lastName = Globals.TestDataStore.getLastName();
long timestamp = Globals.TestDataStore.getTimestamp();
```

#### Utility Methods
```java
// Kontrollo nëse ka kredenciale
if (Globals.TestDataStore.hasCredentials()) {
    // Safe to use
}

// Printo për debugging
Globals.TestDataStore.printStoredData();

// Pastro kredencialet (nëse duhet reset)
Globals.TestDataStore.clear();
```

---

## 🚀 Shembuj të Plotë për Test Cases

### Test 1: Registration + Save Credentials
```java
@Test(priority = 1, groups = "registration")
public void test01_RegisterNewUser() {
    // Generate unique email
    String email = Globals.TestDataStore.generateUniqueEmail("test");
    String firstName = "Test";
    String lastName = "Tester";
    
    // Navigate and register
    AccountRegisterPage registerPage = new AccountRegisterPage();
    registerPage.getUrl(Globals.baseUrl + "register");
    registerPage.registerUser(firstName, lastName, email, Globals.password);
    
    // Verify
    Assert.assertTrue(registerPage.isRegistrationSuccessful());
    
    // ★ SAVE for other tests ★
    Globals.TestDataStore.saveUserCredentials(email, firstName, lastName);
}
```

### Test 2: Login + Add to Cart
```java
@Test(priority = 2, groups = "shopping", dependsOnMethods = "test01_RegisterNewUser")
public void test02_LoginAndAddToCart() {
    // Use saved credentials
    String email = Globals.TestDataStore.getEmail();
    String password = Globals.TestDataStore.getPassword();
    
    // Login
    HomePage homePage = new HomePage();
    homePage.getUrl(Globals.baseUrl);
    homePage.clickLoginLink();
    
    AccountLoginPage loginPage = new AccountLoginPage();
    loginPage.login(email, password);
    Assert.assertTrue(loginPage.isLoginSuccessful());
    
    // Browse and add to cart
    homePage.navigateToApparelCategory();
    
    CategoryPage categoryPage = new CategoryPage();
    categoryPage.clickProductByIndex(0);
    
    ProductDetailsPage productPage = new ProductDetailsPage();
    productPage.addProductToCart("Blue", "M", 1);
    
    // Wait for cart count to update
    By cartItems = By.cssSelector("tr.cart-item-row");
    basePageObject.getWaitUtils().waitUntilCount(cartItems, 1);
    
    Assert.assertTrue(productPage.isNotificationDisplayed());
}
```

### Test 3: Filter Products with Count Wait
```java
@Test(priority = 3)
public void test03_FilterProductsByColor() {
    CategoryPage categoryPage = new CategoryPage();
    categoryPage.getUrl(Globals.baseUrl + "apparel");
    
    By productLocator = By.cssSelector("div.item-box");
    
    // Apply filter
    categoryPage.selectColorFilter("Red");
    
    // Wait until count changes to expected value
    boolean filtered = basePageObject.getWaitUtils().waitUntilCount(productLocator, 3);
    Assert.assertTrue(filtered, "Should show 3 red products");
    
    // Verify
    int actualCount = categoryPage.getProductCount();
    Assert.assertEquals(actualCount, 3);
}
```

---

## ⚠️ Best Practices dhe Pitfalls

### ✅ DO (Bëje Kështu)

```java
// ✅ 1. Përdor waitVisible për By locators
By element = By.id("product-123");
waitUtils.waitVisible(element).click();

// ✅ 2. Verifiko credentials para përdorimit
if (Globals.TestDataStore.hasCredentials()) {
    String email = Globals.TestDataStore.getEmail();
}

// ✅ 3. Save credentials AFTER successful registration
if (registerPage.isRegistrationSuccessful()) {
    Globals.TestDataStore.saveUserCredentials(...);
}

// ✅ 4. Use dependsOnMethods për test dependencies
@Test(dependsOnMethods = "test01_RegisterNewUser")
```

### ❌ DON'T (MOS Bëj Kështu)

```java
// ❌ 1. MOS përdor static email (do conflict)
String email = "test@example.com"; // KEQE!

// ❌ 2. MOS harro të save credentials në Test 1
// Rezultat: Test 2-8 do dështojnë

// ❌ 3. MOS përdor Thread.sleep në vend të waits
Thread.sleep(3000); // KEQE!
waitUtils.waitUntilCount(locator, 5); // MIRË!

// ❌ 4. MOS kontrollo count me polling loops
while (elements.size() != 5) { /* wait */ } // KEQE!
waitUtils.waitUntilCount(locator, 5); // MIRË!
```

---

## 📋 Checklist për Implementim

### Test 1 (Registration)
- [ ] Generate unique email me `TestDataStore.generateUniqueEmail()`
- [ ] Register user me email unique
- [ ] Verify registration successful
- [ ] **SAVE credentials** me `TestDataStore.saveUserCredentials()`
- [ ] Optional: Print stored data për debugging

### Test 2-8 (Login Required)
- [ ] Check credentials exist me `hasCredentials()`
- [ ] Get email me `getEmail()`
- [ ] Get password me `getPassword()`
- [ ] Login me kredencialet
- [ ] Verify login successful
- [ ] Continue me test scenario

### WaitUtils Usage
- [ ] Use `waitVisible(By)` për dynamic elements
- [ ] Use `waitClickable(By)` para clicks
- [ ] Use `waitUntilCssChanged()` për hover effects
- [ ] Use `waitUntilCount()` për filter/cart changes
- [ ] Never use `Thread.sleep()` në production code

---

## 🎯 Rezultati Final

Tani ke një framework të stabilizuar që:
1. ✅ **Waits inteligjent** - waitVisible, waitClickable, waitUntilCssChanged, waitUntilCount
2. ✅ **Kredenciale dinamike** - Email unik për çdo run
3. ✅ **Test dependencies** - Test 1 krijon, Test 2-8 përdorin
4. ✅ **Hover testing** - waitUntilCssChanged për style changes
5. ✅ **Filter validation** - waitUntilCount për product count
6. ✅ **Cart stability** - waitUntilCount për cart items

**Tani testet 3–8 mund të ekzekutohen pa probleme!** 🚀
