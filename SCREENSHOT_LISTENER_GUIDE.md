# Screenshot & Test Listener - Dokumentim

## ✅ Çfarë u Krijua

### 1. **ScreenshotUtils.java** 📷
Utility class për të marrë screenshots automatikisht kur testet dështojnë.

**Vendosja:** `src/test/java/core/utilities/ScreenshotUtils.java`

**Features:**
- Automatic screenshot capture
- Timestamp në file names
- Ruajtje në `target/screenshots/`
- Cleanup methods për screenshots të vjetra
- Error handling

### 2. **TestListener.java** 🎧
TestNG Listener që implementon `ITestListener` për të menaxhuar test lifecycle.

**Vendosja:** `src/test/java/core/utilities/TestListener.java`

**Features:**
- Automatic screenshot në `onTestFailure()`
- Test progress logging (START, PASS, FAIL, SKIP)
- Test suite summary (total, passed, failed, skipped)
- Success rate calculation

---

## 🚀 Si të Përdoret

### Metoda 1: @Listeners Annotation (Recommended)
Shto në test class:

```java
import core.utilities.TestListener;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)
public class MyTestClass {
    
    @Test
    public void test01_Example() {
        // Test code...
        Assert.assertTrue(false); // This will trigger screenshot
    }
}
```

### Metoda 2: testng.xml Configuration
Shto në `testng.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="Test Suite">
    
    <!-- Global listener për të gjitha testet -->
    <listeners>
        <listener class-name="core.utilities.TestListener"/>
    </listeners>
    
    <test name="My Tests">
        <classes>
            <class name="core.tests.MyTestClass"/>
        </classes>
    </test>
    
</suite>
```

---

## 📁 Screenshot Management

### Ku ruhen screenshots?
```
target/
└── screenshots/
    ├── test01_CreateAccount_20260111_143025.png
    ├── test02_Login_20260111_143042.png
    └── test03_AddToCart_20260111_143058.png
```

### Format i emrit të file:
```
<testMethodName>_<timestamp>.png
```
Example: `test01_CreateAccount_20260111_143025.png`

---

## 🎯 TestListener Output

### Kur test fillon:
```
========================================
▶ STARTING TEST: test01_CreateAccount
  Class: core.tests.ExampleTestSuite
========================================
```

### Kur test kalon:
```
========================================
✓ TEST PASSED: test01_CreateAccount
  Duration: 3542ms
========================================
```

### Kur test dështon:
```
========================================
✗ TEST FAILED: test03_AddToCart
  Class: core.tests.ExampleTestSuite
  Reason: Expected true but found false
========================================
📷 Screenshot saved: target/screenshots/test03_AddToCart_20260111_143058.png
```

### Test Suite Summary:
```
╔════════════════════════════════════════╗
║  TEST SUITE FINISHED: E-Commerce Tests
╚════════════════════════════════════════╝
Total Tests:   8
✓ Passed:      6
✗ Failed:      2
⊘ Skipped:     0
Success Rate:  75.00%

Screenshot directory: e:\...\target\screenshots
Total screenshots: 2
╚════════════════════════════════════════╝
```

---

## 🔧 Advanced Usage

### Manual Screenshot Capture
```java
import core.utilities.ScreenshotUtils;
import core.utilities.BaseInformation;

// Në çdo kohë gjatë testit
String screenshotPath = ScreenshotUtils.captureScreenshot(
    BaseInformation.getDriver(), 
    "custom_screenshot_name"
);

System.out.println("Screenshot saved at: " + screenshotPath);
```

### Cleanup Old Screenshots
```java
// Fshi të gjitha screenshots
ScreenshotUtils.cleanupOldScreenshots();

// Fshi screenshots më të vjetra se 7 ditë
ScreenshotUtils.cleanupScreenshotsOlderThan(7);
```

### Screenshot Info
```java
// Printo info për screenshots
ScreenshotUtils.printScreenshotInfo();
// Output:
// Screenshot directory: e:\...\target\screenshots
// Total screenshots: 5
```

---

## 📊 Integration me Test Framework

### ExampleTestSuite.java
```java
@Listeners(TestListener.class)  // ← Aktivizon listener
public class ExampleTestSuite {
    
    @BeforeClass
    public void setUp() {
        // Setup code
    }
    
    @AfterClass
    public void tearDown() {
        BaseInformation.quit();
    }
    
    @Test
    public void test01_Example() {
        // Nëse ky test dështon:
        // 1. Screenshot merret automatikisht
        // 2. Ruhet në target/screenshots/
        // 3. Path printohet në console
    }
}
```

---

## 🎨 Customization

### Custom Screenshot Directory
Ndrysho në `ScreenshotUtils.java`:
```java
private static final String SCREENSHOT_DIR = "test-results/screenshots/";
```

### Custom File Naming
Modifiko metodën `captureScreenshot()`:
```java
String fileName = "FAILED_" + testName + "_" + timestamp + ".png";
```

### Additional Metadata
Shto më shumë info në screenshot:
```java
// Në TestListener.onTestFailure()
result.setAttribute("screenshotPath", screenshotPath);
result.setAttribute("failureReason", throwable.getMessage());
result.setAttribute("timestamp", System.currentTimeMillis());
```

---

## 🐛 Troubleshooting

### Problem: Screenshots nuk merren
**Zgjidhje:**
1. Verifiko që `@Listeners(TestListener.class)` është në test class
2. Ose shto listener në `testng.xml`
3. Kontrollo që driver nuk është null

### Problem: Directory nuk krijohet
**Zgjidhje:**
```java
// ScreenshotUtils krijon directory automatikisht
// Por sigurohu që ka write permissions
File screenshotDir = new File("target/screenshots/");
screenshotDir.mkdirs();
```

### Problem: OutOfMemoryError me screenshots
**Zgjidhje:**
```java
// Cleanup para se të fillojë test suite
@BeforeSuite
public void cleanupBeforeSuite() {
    ScreenshotUtils.cleanupOldScreenshots();
}
```

---

## 📋 Best Practices

### 1. Use @BeforeSuite për Cleanup
```java
@BeforeSuite
public void beforeSuite() {
    // Fshi screenshots të vjetra para se të fillojë suite-i i ri
    ScreenshotUtils.cleanupOldScreenshots();
}
```

### 2. Screenshot vetëm për Failures
```java
// TestListener automatikisht merr screenshot vetëm kur test dështon
// MOS bën manual screenshots në çdo test
```

### 3. Use Descriptive Test Names
```java
// ✅ E mirë - screenshot name: validateUserCanAddToCart_20260111.png
@Test
public void validateUserCanAddToCart() { }

// ❌ Keq - screenshot name: test3_20260111.png
@Test
public void test3() { }
```

### 4. Review Screenshots Pas Run
```bash
# Open screenshots folder
cd target/screenshots/
ls -la

# View screenshots për failures
```

---

## 🎯 Complete Example

### Test Class me Listener:
```java
package core.tests;

import core.utilities.TestListener;
import core.utilities.BaseInformation;
import org.testng.Assert;
import org.testng.annotations.*;

@Listeners(TestListener.class)  // ← Enables auto screenshots
public class CompleteTestExample {
    
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Cleaning up old screenshots...");
        ScreenshotUtils.cleanupScreenshotsOlderThan(7);
    }
    
    @BeforeClass
    public void setUp() {
        // Setup code
    }
    
    @AfterClass
    public void tearDown() {
        BaseInformation.quit();
    }
    
    @Test(priority = 1)
    public void test01_PassingTest() {
        // This will PASS - no screenshot
        Assert.assertTrue(true);
    }
    
    @Test(priority = 2)
    public void test02_FailingTest() {
        // This will FAIL - screenshot automatically captured!
        // File: target/screenshots/test02_FailingTest_20260111_143025.png
        Assert.assertTrue(false, "This test is designed to fail");
    }
}
```

### Run Tests:
```bash
# Via Maven
mvn test

# Via TestNG XML
mvn test -DsuiteXmlFile=testng.xml

# Screenshots për failures do të jenë në:
# target/screenshots/
```

---

## ✅ Summary

| Feature | Implementation | Status |
|---------|---------------|---------|
| Auto Screenshots | TestListener.onTestFailure() | ✅ |
| Screenshot Storage | target/screenshots/ | ✅ |
| Timestamp Naming | testname_YYYYMMDD_HHMMSS.png | ✅ |
| Manual Capture | ScreenshotUtils.captureScreenshot() | ✅ |
| Cleanup Methods | cleanupOldScreenshots() | ✅ |
| Test Progress Logs | START/PASS/FAIL/SKIP | ✅ |
| Suite Summary | Total/Passed/Failed/Success% | ✅ |

**Screenshot & Listener implementimi është i kompletuar!** 📷✅

---

## 🎓 Next Steps

1. ✅ Add `@Listeners(TestListener.class)` në test classes
2. ✅ Ose configure në `testng.xml`
3. ✅ Run tests dhe verify screenshots
4. ✅ Review screenshots për failed tests
5. ✅ Optional: Setup cleanup në @BeforeSuite

**Framework tani ka automatic failure tracking!** 🚀
