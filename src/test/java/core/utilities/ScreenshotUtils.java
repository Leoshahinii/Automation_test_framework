package core.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtils - Utilities për të marrë screenshots gjatë test failures
 * 
 * Përdoret nga TestListener për të ruajtur screenshots automatikisht
 * kur një test dështon.
 */
public class ScreenshotUtils {
    
    private static final String SCREENSHOT_DIR = "target/screenshots/";
    
    /**
     * Merr screenshot dhe e ruan në target/screenshots/
     * 
     * @param driver WebDriver instance
     * @param testName Emri i testit që dështoi
     * @return Path i screenshot file, ose null nëse ka gabim
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            System.err.println("Driver is null, cannot capture screenshot");
            return null;
        }
        
        try {
            // Krijo screenshots directory nëse nuk ekziston
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            
            // Gjenero emrin e file me timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + fileName;
            
            // Merr screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            
            // Kopjo file në target directory
            FileUtils.copyFile(srcFile, destFile);
            
            System.out.println("Screenshot saved: " + filePath);
            return filePath;
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("Unexpected error capturing screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Merr screenshot me emër custom
     * 
     * @param driver WebDriver instance
     * @param fileName Emri i file (pa extension)
     * @return Path i screenshot file
     */
    public static String captureScreenshotWithName(WebDriver driver, String fileName) {
        return captureScreenshot(driver, fileName);
    }
    
    /**
     * Merr screenshot me timestamp
     * 
     * @param driver WebDriver instance
     * @return Path i screenshot file
     */
    public static String captureScreenshotWithTimestamp(WebDriver driver) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        return captureScreenshot(driver, "screenshot_" + timestamp);
    }
    
    /**
     * Fshi të gjitha screenshots e vjetra (opsionale, për cleanup)
     */
    public static void cleanupOldScreenshots() {
        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (screenshotDir.exists() && screenshotDir.isDirectory()) {
                File[] files = screenshotDir.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile() && file.getName().endsWith(".png")) {
                            file.delete();
                        }
                    }
                }
                System.out.println("Old screenshots cleaned up");
            }
        } catch (Exception e) {
            System.err.println("Failed to cleanup screenshots: " + e.getMessage());
        }
    }
    
    /**
     * Fshi screenshots më të vjetra se X ditë
     * 
     * @param days Numri i ditëve
     */
    public static void cleanupScreenshotsOlderThan(int days) {
        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (screenshotDir.exists() && screenshotDir.isDirectory()) {
                long cutoffTime = System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000);
                File[] files = screenshotDir.listFiles();
                if (files != null) {
                    int deletedCount = 0;
                    for (File file : files) {
                        if (file.isFile() && file.getName().endsWith(".png") 
                            && file.lastModified() < cutoffTime) {
                            if (file.delete()) {
                                deletedCount++;
                            }
                        }
                    }
                    System.out.println("Cleaned up " + deletedCount + " screenshots older than " + days + " days");
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to cleanup old screenshots: " + e.getMessage());
        }
    }
    
    /**
     * Merr informacion për screenshot directory
     */
    public static void printScreenshotInfo() {
        File screenshotDir = new File(SCREENSHOT_DIR);
        if (screenshotDir.exists() && screenshotDir.isDirectory()) {
            File[] files = screenshotDir.listFiles();
            int count = (files != null) ? files.length : 0;
            System.out.println("Screenshot directory: " + screenshotDir.getAbsolutePath());
            System.out.println("Total screenshots: " + count);
        } else {
            System.out.println("Screenshot directory does not exist: " + SCREENSHOT_DIR);
        }
    }
}
