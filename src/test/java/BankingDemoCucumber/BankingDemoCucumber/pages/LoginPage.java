package BankingDemoCucumber.BankingDemoCucumber.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//p[@class='mt-0.5 text-sm text-slate-500']")
    private WebElement checkTitle;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoginHeadingDisplayed() {
        return checkTitle.isDisplayed() && !checkTitle.getText().trim().isEmpty();
    }

    public String getLoginHeadingText() {
        return checkTitle.getText().trim();
    }
}