package stepsdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.AccountPage;
import pages.LoginPage;


public class LoginPageSteps {
    private final LoginPage loginPage = new LoginPage();
    private final AccountPage accountPage = new AccountPage();

    @Given("the user is on the Login page")
    public void theUserIsOnTheLoginPage() {
        Assert.assertTrue(loginPage.waitForDisplayed(), "Login page is not Displayed");
    }

    @When("the user clicks the Login button")
    public void theUserClicksTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @When("the user enters a username or email {string}")
    public void theUserEntersAUsernameOrEmail(String uname) {
        if (!uname.isEmpty()) {
            loginPage.enterEmail(uname);
        }
    }

    @When("the user enters a passwords {string}")
    public void theUserEntersAPasswords(String pass) {
        if (!pass.isEmpty()) {
            loginPage.enterPassword(pass);
        }
    }
    @Then("{string} should be displayed")
    public void resultShouldBeDisplayed(String result) {

        if (result.equals("success")) {
            Assert.assertTrue(accountPage.waitForDisplayed(), "User was not redirected after successful login");
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains(result), "Expected error message not displayed");
        }
    }


}
