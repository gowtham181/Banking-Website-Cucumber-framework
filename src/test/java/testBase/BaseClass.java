
package testBase;

import org.openqa.selenium.WebDriver;

import Factory.driverFactory;
import Utilities.Configreader;

public class BaseClass {

    // Initialize browser and launch application
    public void launchApplication() {

    	Configreader.loadProperties();

        String browser = Configreader.getProperty("browser");
        String url = Configreader.getProperty("url");

        driverFactory.initDriver(browser);

        driverFactory.getDriver().get(url);
    }

    // Return WebDriver instance
    public static WebDriver getDriver() {

        return driverFactory.getDriver();
    }

    // Close browser
    public void closeBrowser() {

    	driverFactory.quitDriver();
    }
}
