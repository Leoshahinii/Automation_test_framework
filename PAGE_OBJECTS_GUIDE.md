# Page Objects dhe Elements - Dokumentim

## Struktura e Krijuar

### Page Objects (pages/)

1. **HomePage** - Faqja kryesore e aplikacionit
   - Navigim në kategori
   - Kërkimi i produkteve
   - Lidhje me login/register/wishlist/cart

2. **AccountRegisterPage** - Faqja e regjistrimit të përdoruesit
   - Plotësimi i formës së regjistrimit
   - Verifikimi i regjistrimit të suksesshëm
   - (RegisterPage ekziston ende për backward compatibility)

3. **AccountLoginPage** - Faqja e hyrjes në sistem
   - Login me email dhe password
   - Remember me functionality
   - Forgot password

4. **CategoryPage** - Faqja e listimit të produkteve (Woman/Man/Sale)
   - Shfaqja e produkteve
   - Filtrimi dhe sorting
   - Përzgjedhja e sub-kategorive
   - Navigimi me pagination

5. **ProductDetailsPage** - Faqja e detajeve të produktit
   - Zgjedhja e color/size
   - Vendosja e sasive
   - Shtimi në cart/wishlist
   - Menaxhimi i notifikimeve

6. **WishlistPage** - Faqja e wishlist
   - Menaxhimi i produkteve në wishlist
   - Shtimi në cart nga wishlist
   - Fshirja e produkteve

7. **CartPage** - Faqja e shportës
   - Menaxhimi i produkteve në shportë
   - Aplikimi i discount codes
   - Estimimi i shipping
   - Vazhdimi në checkout

### Elements (elements/)

1. **HomePageElements** - Web elements për faqen kryesore
2. **LoginPageElements** - Web elements për faqen e login
3. **CategoryPageElements** - Web elements për faqet e kategorive
4. **ProductDetailsElements** - Web elements për faqen e detajeve
5. **WishlistPageElements** - Web elements për faqen e wishlist
6. **CartPageElements** - Web elements për faqen e cart
7. **RegisterPageElements** - (Ekziston nga më parë)

## Përmirësimet në BaseInformation

### Driver Stability
- ✅ Driver krijohet një herë për test suite (Singleton pattern)
- ✅ Implicit wait = 0 (përdoren vetëm explicit waits)
- ✅ ChromeOptions të konfiguruar për stabilitet
- ✅ Proper cleanup në quit() metodë

### Karakteristikat
```java
// Driver me ChromeOptions
ChromeOptions options = new ChromeOptions();
options.addArguments("--start-maximized");
options.addArguments("--disable-notifications");
driver = new ChromeDriver(options);
// PA implicit wait - përdorni explicit waits në BasePageObject
```

## Si të Përdorni Page Objects

### Shembull 1: Login Flow
```java
HomePage homePage = new HomePage();
homePage.getUrl("https://demowebshop.tricentis.com/");
homePage.clickLoginLink();

AccountLoginPage loginPage = new AccountLoginPage();
loginPage.login("user@example.com", "password");
```

### Shembull 2: Shtimi i Produktit në Cart
```java
CategoryPage categoryPage = new CategoryPage();
categoryPage.getUrl("https://demowebshop.tricentis.com/apparel-shoes");
categoryPage.clickProductByIndex(0);

ProductDetailsPage productPage = new ProductDetailsPage();
productPage.addProductToCart("Red", "Large", 2);
```

### Shembull 3: Menaxhimi i Wishlist
```java
WishlistPage wishlistPage = new WishlistPage();
wishlistPage.getUrl("https://demowebshop.tricentis.com/wishlist");
wishlistPage.addProductToCartByIndex(0, 1);
```

### Shembull 4: Checkout Flow
```java
CartPage cartPage = new CartPage();
cartPage.getUrl("https://demowebshop.tricentis.com/cart");
cartPage.applyDiscountCode("SAVE10");
cartPage.proceedToCheckout(true); // Accept terms
```

## Best Practices

### 1. Explicit Waits
Gjithmonë përdorni explicit waits përmes BasePageObject:
```java
basePageObject.getWaitUtils().waitForElementClickable(element).click();
```

### 2. Driver Lifecycle
- Driver krijohet automatikisht në first call
- Mbyllni driver në @AfterClass ose @AfterSuite:
```java
@AfterClass
public void tearDown() {
    BaseInformation.quit();
}
```

### 3. Page Object Methods
Krijoni metoda të qarta dhe të ripërdorshme:
```java
// ✅ E mirë - metoda specifike
public void addProductToCart(String color, String size, int quantity)

// ❌ Keq - shumë veprime në një metodë
public void doEverything()
```

### 4. Elements Naming
Përdorni emra deskriptivë:
```java
// ✅ E mirë
public WebElement addToCartButton;

// ❌ Keq
public WebElement btn1;
```

## Testet që Përfitojnë

Këto Page Objects mbështesin testet 3–8 që lëvizin në shumë faqe:
- Test 3: Browse Category → Product Details → Add to Cart
- Test 4: Search Product → Add to Wishlist → Move to Cart
- Test 5: Login → Browse → Checkout
- Test 6: Register → Add Multiple Products → Apply Coupon
- Test 7: Compare Products → Add to Cart
- Test 8: E2E Full Purchase Flow

## Notes

- **RegisterPage** ekziston ende për backward compatibility
- **AccountRegisterPage** është emri i ri i rekomanduar
- Të gjitha page objects përdorin të njëjtin pattern për konsistencë
- Explicit waits janë të preferuara për stabilitet
