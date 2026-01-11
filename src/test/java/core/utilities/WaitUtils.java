package core.utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {
    private Duration defaultDuration;
    private WebDriver driver = BaseInformation.getDriver();
    
    public WaitUtils(BaseInformation baseInformation, Duration defaultDuration) {
        this.defaultDuration = defaultDuration;
    }

    public static void waitFor(long mills) {
        try {
            Thread.sleep(mills);
        } catch (InterruptedException e1) {
            System.out.println("ERROR in waitForMethod");
        }
    }

    public WebElement waitForElementVisibleWithCustomTime(long mills, By locator) {
        WebDriverWait wait = new WebDriverWait(driver,  Duration.ofMillis(mills));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementVisibleWithCustomTime(long mills, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver,  Duration.ofMillis(mills));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForElementclicableWithCustomTime(long mills, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver,  Duration.ofMillis(mills));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public WebElement waitForElementClickable(WebElement element) {
        return waitForElementclicableWithCustomTime(defaultDuration.toMillis(), element);
    }

    public WebElement waitForElementVisible(WebElement element) {
        return waitForElementVisibleWithCustomTime(defaultDuration.toMillis(), element);
    }

    public WebElement waitForElementVisible(By locator) {
        return waitForElementVisibleWithCustomTime(defaultDuration.toMillis(), locator);
    }

    public void waitForAttributePresentWithCustomWaitTime(long mills, WebElement element,
                                                          String nameOfAttribute) {
        int milsWaitStep = 500;
        long numberOfLoops = mills / milsWaitStep;
        for (int i = 0; i < numberOfLoops; i++) {
            try {
                element.getAttribute(nameOfAttribute);
            } catch (Exception ex) {
                waitFor(milsWaitStep);
            }
        }
    }

    public void waitForAttributePresent(WebElement element, String nameOfAttribute) {
        waitForAttributePresentWithCustomWaitTime(defaultDuration.toMillis(), element, nameOfAttribute);
    }

    public List<WebElement> waitForAllElementsVisible(List<WebElement> elements) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
        return elements;
    }


    public void waitForElementAbsent(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        wait.until(ExpectedConditions.invisibilityOf(element));
    }



    public WebElement waitForElementPresent(long mills, WebElement element) {
        int milsWaitStep = 500;
        long numberOfLoops = mills / milsWaitStep;
        for (int i = 0; i < numberOfLoops; i++) {
            try {
                element.getLocation();
                return element;
            } catch (Exception ex) {
                waitFor(milsWaitStep);
            }
        }
        throw new AssertionError("Target element absent");
    }

    public WebElement waitForElementPresent(WebElement element) {
        waitForElementPresent(30000, element);
        waitFor(1000);
        return element;
    }

    /**
     * Prit derisa një element të jetë visible (përdor By locator)
     * @param locator By locator për elementin
     * @return WebElement kur është visible
     */
    public WebElement waitVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Prit derisa një element të jetë visible me custom timeout
     * @param locator By locator për elementin
     * @param timeoutInSeconds Timeout në sekonda
     * @return WebElement kur është visible
     */
    public WebElement waitVisible(By locator, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Prit derisa një element të jetë clickable (përdor By locator)
     * @param locator By locator për elementin
     * @return WebElement kur është clickable
     */
    public WebElement waitClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Prit derisa një element të jetë clickable me custom timeout
     * @param locator By locator për elementin
     * @param timeoutInSeconds Timeout në sekonda
     * @return WebElement kur është clickable
     */
    public WebElement waitClickable(By locator, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Prit derisa një CSS property të ndryshojë vlerën (për hover effects, style changes)
     * @param element WebElement që monitorohet
     * @param cssProp Emri i CSS property (p.sh. "color", "background-color")
     * @param oldValue Vlera e vjetër që duhet të ndryshojë
     * @return true nëse CSS property ndryshoi
     */
    public boolean waitUntilCssChanged(WebElement element, String cssProp, String oldValue) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        try {
            return wait.until(driver -> {
                String currentValue = element.getCssValue(cssProp);
                return !currentValue.equals(oldValue);
            });
        } catch (TimeoutException e) {
            System.out.println("CSS property '" + cssProp + "' did not change from: " + oldValue);
            return false;
        }
    }

    /**
     * Prit derisa një CSS property të ndryshojë vlerën me custom timeout
     * @param element WebElement që monitorohet
     * @param cssProp Emri i CSS property
     * @param oldValue Vlera e vjetër
     * @param timeoutInSeconds Timeout në sekonda
     * @return true nëse CSS property ndryshoi
     */
    public boolean waitUntilCssChanged(WebElement element, String cssProp, String oldValue, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        try {
            return wait.until(driver -> {
                String currentValue = element.getCssValue(cssProp);
                return !currentValue.equals(oldValue);
            });
        } catch (TimeoutException e) {
            System.out.println("CSS property '" + cssProp + "' did not change from: " + oldValue);
            return false;
        }
    }

    /**
     * Prit derisa numri i elementeve të jetë i barabartë me expected (për filter count, cart items)
     * @param listItems By locator për listën e elementeve
     * @param expected Numri i pritshëm i elementeve
     * @return true nëse numri i elementeve është i barabartë me expected
     */
    public boolean waitUntilCount(By listItems, int expected) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.numberOfElementsToBe(listItems, expected));
            return elements != null && elements.size() == expected;
        } catch (TimeoutException e) {
            int actualCount = driver.findElements(listItems).size();
            System.out.println("Expected " + expected + " elements, but found: " + actualCount);
            return false;
        }
    }

    /**
     * Prit derisa numri i elementeve të jetë i barabartë me expected me custom timeout
     * @param listItems By locator për listën e elementeve
     * @param expected Numri i pritshëm i elementeve
     * @param timeoutInSeconds Timeout në sekonda
     * @return true nëse numri i elementeve është i barabartë me expected
     */
    public boolean waitUntilCount(By listItems, int expected, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.numberOfElementsToBe(listItems, expected));
            return elements != null && elements.size() == expected;
        } catch (TimeoutException e) {
            int actualCount = driver.findElements(listItems).size();
            System.out.println("Expected " + expected + " elements, but found: " + actualCount);
            return false;
        }
    }

    /**
     * Prit derisa numri i elementeve të jetë më i madh se një minimum
     * @param listItems By locator për listën e elementeve
     * @param minCount Numri minimal i elementeve
     * @return true nëse numri i elementeve >= minCount
     */
    public boolean waitUntilCountAtLeast(By listItems, int minCount) {
        WebDriverWait wait = new WebDriverWait(driver, defaultDuration);
        try {
            return wait.until(driver -> {
                int actualCount = driver.findElements(listItems).size();
                return actualCount >= minCount;
            });
        } catch (TimeoutException e) {
            int actualCount = driver.findElements(listItems).size();
            System.out.println("Expected at least " + minCount + " elements, but found: " + actualCount);
            return false;
        }
    }

}
