
package Factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import Utilities.Configreader;

import java.time.Duration;

public class driverFactory {

    private static final ThreadLocal<WebDriver> driver =new ThreadLocal<>();

    public static void initDriver(String browser) {

        WebDriver webDriver;

        switch (browser.toLowerCase()) {

            case "chrome":
                webDriver = new ChromeDriver();
                break;

            case "edge":
                webDriver = new EdgeDriver();
                break;

            case "firefox":
                webDriver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        }

        driver.set(webDriver);

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(Configreader.getProperty("implicitWait"))
        	    )
        	);
    }

    public static WebDriver getDriver() {

        if (driver.get() == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call initDriver() first.");
        }

        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
