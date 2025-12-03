package stepsdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.RegistrationPage;
import utils.DriverManager;

public class RegistrationSteps {

    RegistrationPage registrationPage = new RegistrationPage(DriverManager.getDriver());

    @Given("the user is on the Candidate Registration page")
    public void theUserIsRedirectedToThePage() {
        Assert.assertTrue(registrationPage.waitForDisplayed(), "Candidate Registration page is not displayed yet");
    }

    @When("the user enters a username {string}")
    public void theUserEntersUsername(String username) {
        if (!username.isEmpty()) {
            registrationPage.enterUsername(username);
        }
    }

    @When("the user enters an email {string}")
    public void theUserEntersEmail(String email) {
        if (!email.isEmpty()) {
            registrationPage.enterEmail(email);
        }
    }

    @When("the user enters a password {string}")
    public void theUserEntersPassword(String password) {
        if (!password.isEmpty()) {
            registrationPage.enterPassword(password);
        }
    }

    @When("the user confirms the password {string}")
    public void theUserConfirmsPassword(String confirmPassword) {
        if (!confirmPassword.isEmpty()) {
            registrationPage.enterConfirmPassword(confirmPassword);
        }
    }

    @When("the user clicks the Register button")
    public void theUserClicksTheButton() {
        registrationPage.clickSubmitButton();
    }

    @Then("{string} should be displayed on registration")
    public void resultShouldBeDisplayedOnRegistration(String result) {

        if (result.equals("success")) {
            Assert.assertTrue(
                    registrationPage.isRegistrationSuccessful(),
                    "User was not redirected to verification page"
            );
        } else {
            Assert.assertTrue(
                    registrationPage.getErrorMessage(result),
                    "Expected error message not displayed"
            );
        }
    }

}
