package BankingDemoCucumber.BankingDemoCucumber;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;	
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import testBase.BaseClass;

public class Hooks {

    private final BaseClass baseClass = new BaseClass();
	private WebDriver driver;

    @Before
    public void setUp() {
        baseClass.launchApplication();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                driver = BaseClass.getDriver();
                if (driver instanceof TakesScreenshot) {
                    byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", scenario.getName());
                }
            }
        } catch (Exception e) {
            System.err.println("Could not capture failure screenshot: " + e.getMessage());
        } finally {
            baseClass.closeBrowser();
        }
    }
}