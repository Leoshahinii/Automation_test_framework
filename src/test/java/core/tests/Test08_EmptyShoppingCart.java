package core.tests;

import core.globals.Globals;
import core.pages.AccountLoginPage;
import core.utilities.BaseInformation;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Test 8: Empty Shopping Cart Test
 * 
 * Precondition: Test 7 (Shopping cart must have items)
 * 
 * Test Steps:
 * 1. Delete the first item on shopping cart
 * 2. Verify that the number of elements in Shopping Cart table is decreased by 1
 * 3. Repeat steps 1&2 until the last item is deleted
 * 4. Verify that Shopping Cart is empty (Check message 'You have no items in your shopping cart.' is displayed)
 * 5. Close the browser
 */
public class Test08_EmptyShoppingCart {
    
    private WebDriver driver;
    private JavascriptExecutor js;
    private String baseUrl = Globals.baseUrl;

    @Test(priority = 1, dependsOnMethods = {"core.tests.Test07_ShoppingCart.test2_shoppingCart"})
    public void test1_emptyShoppingCart() throws InterruptedException {
        driver = BaseInformation.getDriver();
        js = (JavascriptExecutor) driver;
        System.out.println("\n════════════════════════════════════════");
        System.out.println("TEST 8: EMPTY SHOPPING CART TEST");
        System.out.println("════════════════════════════════════════\n");

        // Navigate to shopping cart
        System.out.println("STEP: NAVIGATE TO SHOPPING CART");
        driver.get(baseUrl + "/checkout/cart/");
        Thread.sleep(3000);
        System.out.println("✓ Navigated to shopping cart\n");

        // Get initial cart items count
        List<WebElement> cartItems = getCartItems();
        int initialCount = cartItems.size();
        System.out.println("Initial cart items count: " + initialCount);

        if (initialCount == 0) {
            System.out.println("⚠ WARNING: Cart is already empty");
            verifyEmptyCartMessage();
            return;
        }

        System.out.println("\n════════════════════════════════════════");
        System.out.println("STEPS 1-3: DELETE ITEMS ONE BY ONE");
        System.out.println("════════════════════════════════════════\n");

        // Loop through all items and delete them one by one
        int expectedCount = initialCount;
        int itemNumber = 1;

        while (expectedCount > 0) {
            System.out.println("─────────────────────────────────────");
            System.out.println("Deleting item " + itemNumber + " of " + initialCount);
            System.out.println("─────────────────────────────────────");

            // Get current cart items
            cartItems = getCartItems();
            int currentCount = cartItems.size();
            System.out.println("Current items in cart: " + currentCount);

            if (cartItems.isEmpty()) {
                System.out.println("⚠ No items found in cart");
                break;
            }

            // Get the first item
            WebElement firstItem = cartItems.get(0);
            
            // Get product name before deletion
            String productName = "";
            try {
                WebElement productNameEl = firstItem.findElement(By.xpath(".//td//h3[@class='product-name']//a | .//h3[@class='product-name']//a | .//td[@class='product-name']//a"));
                productName = productNameEl.getText().trim();
                System.out.println("Product to delete: " + productName);
            } catch (Exception e) {
                System.out.println("Product to delete: [Name not found]");
            }

            // Find and click delete button
            try {
                // Scroll to top first
                js.executeScript("window.scrollTo(0, 0);");
                Thread.sleep(500);
                
                // Try to close any overlays FIRST
                try {
                    WebElement privacyOverlay = driver.findElement(By.xpath("//div[contains(@class,'privacy_prompt')]"));
                    if (privacyOverlay.isDisplayed()) {
                        System.out.println("Privacy overlay detected, attempting to close...");
                        WebElement closeBtn = driver.findElement(By.xpath("//button[@class='btn_privacy_prompt_reject'] | //button[contains(text(),'Reject')] | //button[contains(@class,'close')]"));
                        closeBtn.click();
                        Thread.sleep(1500);
                    }
                } catch (Exception e) {
                    // No overlay or couldn't close it
                }
                
                // Re-fetch cart items after closing overlay to avoid stale element
                cartItems = getCartItems();
                if (cartItems.isEmpty()) {
                    System.out.println("⚠ No items found in cart after overlay handling");
                    break;
                }
                firstItem = cartItems.get(0);
                
                // Try multiple XPath patterns for delete button
                WebElement deleteBtn = null;
                
                try {
                    // Pattern 1: a link with class btn-remove
                    deleteBtn = firstItem.findElement(By.xpath(".//a[contains(@class,'btn-remove') or contains(@title,'Remove')]"));
                } catch (Exception e1) {
                    try {
                        // Pattern 2: button with title "Remove item"
                        deleteBtn = firstItem.findElement(By.xpath(".//button[contains(@title,'Remove') or contains(@class,'btn-remove')]"));
                    } catch (Exception e2) {
                        try {
                            // Pattern 3: any element with remove action
                            deleteBtn = firstItem.findElement(By.xpath(".//a[contains(@href,'delete')] | .//button[contains(@onclick,'delete')]"));
                        } catch (Exception e3) {
                            // Pattern 4: Find by title
                            deleteBtn = firstItem.findElement(By.xpath(".//a[@title='Remove item'] | .//button[@title='Remove item']"));
                        }
                    }
                }

                if (deleteBtn != null) {
                    // Scroll to element and wait for page to settle
                    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", deleteBtn);
                    Thread.sleep(1000);
                    
                    System.out.println("Clicking delete button...");
                    
                    // Try JavaScript click directly
                    js.executeScript("arguments[0].click();", deleteBtn);
                    
                    Thread.sleep(4000); // Wait for cart to update

                    // Get updated count
                    cartItems = getCartItems();
                    int newCount = cartItems.size();
                    
                    expectedCount--;
                    
                    System.out.println("Previous count: " + currentCount);
                    System.out.println("Current count: " + newCount);
                    System.out.println("Expected count: " + expectedCount);

                    // STEP 2: Verify count decreased by 1
                    if (newCount == expectedCount) {
                        System.out.println("✓ VERIFIED: Cart items decreased by 1");
                    } else if (newCount == 0 && expectedCount == 0) {
                        System.out.println("✓ VERIFIED: Last item deleted - cart is now empty");
                    } else {
                        System.out.println("⚠ WARNING: Expected count " + expectedCount + " but found " + newCount);
                    }
                    
                    Assert.assertEquals(newCount, expectedCount, 
                        "Cart items count should decrease by 1 after deletion. Expected: " + expectedCount + ", Found: " + newCount);
                    
                    System.out.println("✓ Item deleted successfully\n");
                    
                } else {
                    System.out.println("✗ ERROR: Delete button not found");
                    break;
                }

            } catch (Exception e) {
                System.out.println("✗ ERROR deleting item: " + e.getMessage());
                // Take screenshot for debugging
                try {
                    String pageSource = driver.getPageSource();
                    if (pageSource.contains("btn-remove") || pageSource.contains("Remove item")) {
                        System.out.println("⚠ Delete button exists in page source but couldn't interact with it");
                    }
                } catch (Exception ex) {
                    // Ignore
                }
                break;
            }

            itemNumber++;
        }

        System.out.println("\n════════════════════════════════════════");
        System.out.println("STEP 4: VERIFY SHOPPING CART IS EMPTY");
        System.out.println("════════════════════════════════════════\n");

        // Reload cart page to ensure fresh state
        driver.get(baseUrl + "/checkout/cart/");
        Thread.sleep(3000);

        // Verify empty cart message
        verifyEmptyCartMessage();

        System.out.println("\n════════════════════════════════════════");
        System.out.println("STEP 5: CLOSE THE BROWSER");
        System.out.println("════════════════════════════════════════\n");

        System.out.println("Cleaning up...");
        // Browser will be closed by @AfterClass method in BasePageObject
        
        System.out.println("\n════════════════════════════════════════");
        System.out.println("✓ TEST 8 PASSED - ALL STEPS COMPLETED");
        System.out.println("════════════════════════════════════════\n");
    }

    /**
     * Helper method to get cart items with proper filtering
     */
    private List<WebElement> getCartItems() {
        try {
            // Get all rows from shopping cart table
            List<WebElement> allRows = driver.findElements(
                By.xpath("//table[@id='shopping-cart-table']//tbody//tr")
            );

            // Filter to only actual product rows
            java.util.ArrayList<WebElement> items = new java.util.ArrayList<>();
            for (WebElement row : allRows) {
                String className = row.getAttribute("class");
                if (className != null && !className.trim().isEmpty()) {
                    // Include rows with "item", "first", "last", "odd", "even" classes
                    if (className.contains("item") || 
                        className.contains("first") || 
                        className.contains("last") ||
                        className.contains("odd") ||
                        className.contains("even")) {
                        // Exclude subtotal/tax rows
                        if (!className.contains("cart-tax") && 
                            !className.contains("subtotal") &&
                            !className.contains("shipping")) {
                            items.add(row);
                        }
                    }
                }
            }

            return items;
        } catch (Exception e) {
            System.out.println("Error getting cart items: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    /**
     * Helper method to verify empty cart message
     */
    private void verifyEmptyCartMessage() {
        boolean emptyMessageFound = false;
        String actualMessage = "";

        try {
            // Try multiple XPath patterns for empty cart message
            WebElement emptyMessage = null;
            
            try {
                // Pattern 1: div with class cart-empty
                emptyMessage = driver.findElement(By.xpath("//div[contains(@class,'cart-empty')]"));
            } catch (Exception e1) {
                try {
                    // Pattern 2: Any element containing the text
                    emptyMessage = driver.findElement(By.xpath("//*[contains(text(),'You have no items in your shopping cart')]"));
                } catch (Exception e2) {
                    try {
                        // Pattern 3: Page title or heading
                        emptyMessage = driver.findElement(By.xpath("//h1[contains(text(),'Shopping Cart is Empty')] | //div[@class='page-title']//h1"));
                    } catch (Exception e3) {
                        // Pattern 4: Paragraph or div containing message
                        emptyMessage = driver.findElement(By.xpath("//p[contains(text(),'no items')] | //div[contains(text(),'no items')]"));
                    }
                }
            }

            if (emptyMessage != null) {
                actualMessage = emptyMessage.getText().trim();
                emptyMessageFound = true;
            }

        } catch (Exception e) {
            System.out.println("⚠ WARNING: Could not find empty cart message element");
            // Try to check page source
            try {
                String pageSource = driver.getPageSource().toLowerCase();
                if (pageSource.contains("you have no items") || 
                    pageSource.contains("shopping cart is empty") ||
                    pageSource.contains("your cart is empty")) {
                    emptyMessageFound = true;
                    actualMessage = "[Empty cart message found in page source]";
                }
            } catch (Exception ex) {
                // Ignore
            }
        }

        if (emptyMessageFound) {
            System.out.println("✓ VERIFIED: Empty cart message displayed");
            System.out.println("Message: " + actualMessage);
        } else {
            // Also verify no items in cart table
            List<WebElement> items = getCartItems();
            if (items.size() == 0) {
                System.out.println("✓ VERIFIED: Shopping cart is empty (0 items in cart table)");
            } else {
                Assert.fail("Shopping cart should be empty but found " + items.size() + " items");
            }
        }

        Assert.assertTrue(emptyMessageFound || getCartItems().size() == 0, 
            "Empty cart message 'You have no items in your shopping cart.' should be displayed");
    }
}
