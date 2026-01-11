package core.utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseInformation {

    public static BaseInformation getBaseInformation(){
       return new BaseInformation();
    }
    
    private static WebDriver driver;
    
    /**
     * Singleton WebDriver - krijohet një herë për test suite
     * Implicit wait = 0 (përdorim explicit waits)
     */
    public static WebDriver getDriver(){
        if(driver == null){
            String browserType = ConfigurationReader.getProperty("browser").toLowerCase();
            switch (browserType){
                case "chrome":
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");
                    options.addArguments("--disable-notifications");
                    driver = new ChromeDriver(options);
                    // Implicit wait = 0 (preferohen explicit waits)
                    break;
                case "firefox":
                    System.setProperty("","");
                    driver = new FirefoxDriver();
                    driver.manage().window().maximize();
                    break;
                default:
                    throw new IllegalArgumentException("Browser type not supported: " + browserType);
            }
        }
        return driver;
    }

    /**
     * Mbyll driver dhe e vendos null për të lejuar ri-inicializim
     */
    public static void quit() {
        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }

}