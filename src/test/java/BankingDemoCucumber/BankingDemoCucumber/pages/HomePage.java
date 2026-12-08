package BankingDemoCucumber.BankingDemoCucumber.pages;

import BankingDemoCucumber.BankingDemoCucumber.TestContext;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By signInLink = By.cssSelector("[data-test='nav-sign-in']");

    public HomePage(TestContext context) {
        super(context.driver);
    }

    public void navigateToSignIn() {
        driver.findElement(signInLink).click();
    }
}
