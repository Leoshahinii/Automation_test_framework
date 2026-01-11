package core.utilities;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - TestNG Listener për të menaxhuar test lifecycle events
 * 
 * Automatikisht merr screenshot kur një test dështon dhe e ruan në
 * target/screenshots/<testname>_<timestamp>.png
 * 
 * PËRDORIMI:
 * 1. Në test class: @Listeners(TestListener.class)
 * 2. Ose në testng.xml: <listeners><listener class-name="core.utilities.TestListener"/></listeners>
 */
public class TestListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getName();
        System.out.println("\n========================================");
        System.out.println("▶ STARTING TEST: " + testName);
        System.out.println("  Class: " + className);
        System.out.println("========================================");
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("\n========================================");
        System.out.println("✓ TEST PASSED: " + testName);
        System.out.println("  Duration: " + duration + "ms");
        System.out.println("========================================");
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getName();
        Throwable throwable = result.getThrowable();
        
        System.err.println("\n========================================");
        System.err.println("✗ TEST FAILED: " + testName);
        System.err.println("  Class: " + className);
        if (throwable != null) {
            System.err.println("  Reason: " + throwable.getMessage());
        }
        System.err.println("========================================");
        
        // ★★★ Merr Screenshot ★★★
        try {
            WebDriver driver = BaseInformation.getDriver();
            if (driver != null) {
                String screenshotPath = ScreenshotUtils.captureScreenshot(driver, testName);
                if (screenshotPath != null) {
                    System.err.println("📷 Screenshot saved: " + screenshotPath);
                    // Shto screenshot path në test result (për reports)
                    result.setAttribute("screenshotPath", screenshotPath);
                }
            } else {
                System.err.println("⚠ Cannot capture screenshot: Driver is null");
            }
        } catch (Exception e) {
            System.err.println("⚠ Failed to capture screenshot: " + e.getMessage());
        }
        
        // Printo stack trace për debugging
        if (throwable != null) {
            throwable.printStackTrace();
        }
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("\n========================================");
        System.out.println("⊘ TEST SKIPPED: " + testName);
        System.out.println("========================================");
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not commonly used
        String testName = result.getMethod().getMethodName();
        System.out.println("\n========================================");
        System.out.println("⚠ TEST FAILED (within success percentage): " + testName);
        System.out.println("========================================");
    }
    
    @Override
    public void onStart(ITestContext context) {
        String suiteName = context.getName();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  TEST SUITE STARTED: " + suiteName);
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Output directory: " + context.getOutputDirectory());
        System.out.println("Total tests to run: " + context.getAllTestMethods().length);
        System.out.println();
    }
    
    @Override
    public void onFinish(ITestContext context) {
        String suiteName = context.getName();
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        int total = passed + failed + skipped;
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  TEST SUITE FINISHED: " + suiteName);
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Total Tests:   " + total);
        System.out.println("✓ Passed:      " + passed);
        System.out.println("✗ Failed:      " + failed);
        System.out.println("⊘ Skipped:     " + skipped);
        
        // Llogarit success rate
        if (total > 0) {
            double successRate = (passed * 100.0) / total;
            System.out.println(String.format("Success Rate:  %.2f%%", successRate));
        }
        
        // Printo screenshot info
        System.out.println();
        ScreenshotUtils.printScreenshotInfo();
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}
