package BankingDemoCucumber.BankingDemoCucumber.steps;

/*package BankingDemoCucumber.BankingDemoCucumber.steps;

import static org.testng.AssertJUnit.assertTrue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import testBase.BaseClass;
import io.cucumber.java.en.Given;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import Factory.driverFactory;

import BankingDemoCucumber.BankingDemoCucumber.pages.AccountPage;
import BankingDemoCucumber.BankingDemoCucumber.pages.HomePage;
import BankingDemoCucumber.BankingDemoCucumber.pages.LoginPage;
import BankingDemoCucumber.BankingDemoCucumber.properties.Environment;
import org.picocontainer.annotations.Inject;

public class LoginSteps {
    @Inject
    HomePage homePage;
    @Inject
    LoginPage loginPage;
    @Inject
    AccountPage accountPage;

   /* @Given("the customer is on the Secure Bank login page")
    public void the_customer_is_on_the_secure_bank_login_page() {
        // Write code here that turns the phrase above into concrete actions
    	
    	
        throw new io.cucumber.java.PendingException();
    }

    @When("the customer enters the username {string}")
    public void the_customer_enters_the_username(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("the customer enters the password {string}")
    public void the_customer_enters_the_password(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("the customer checks the remember me box")
    public void the_customer_checks_the_remember_me_box() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("the customer clicks the signin button")
    public void the_customer_clicks_the_signin_button() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("the customer should able to look the successful login")
    public void the_customer_should_able_to_look_the_successful_login() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("the customer should be in the dashboard tab")
    public void the_customer_should_be_in_the_dashboard_tab() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    
    
    private LoginPage loginPage;

    @Given("the customer is on the SecureBank login page")
    public void the_customer_is_on_the_secure_bank_login_page() {
        loginPage = new LoginPage(BaseClass.getDriver());
    }

    @Then("the login heading {string} should be displayed")
    public void the_login_heading_should_be_displayed(String expectedHeading) {
        Assertions.assertThat(loginPage.isLoginHeadingDisplayed())
            .as("Login heading visibility")
            .isTrue();

        Assertions.assertThat(loginPage.getLoginHeadingText())
            .as("Login heading text")
            .isEqualTo(expectedHeading);
    }
}*/

import org.assertj.core.api.Assertions;

import BankingDemoCucumber.BankingDemoCucumber.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import testBase.BaseClass;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("the customer is on the SecureBank login page")
    public void the_customer_is_on_the_secure_bank_login_page() {
        loginPage = new LoginPage(BaseClass.getDriver());
    }

    @Then("the login heading {string} should be displayed")
    public void the_login_heading_should_be_displayed(String expectedHeading) {
        Assertions.assertThat(loginPage.isLoginHeadingDisplayed()).as("Login heading visibility").isTrue();

        Assertions.assertThat(loginPage.getLoginHeadingText()).as("Login heading text").isEqualTo(expectedHeading);
    }
}