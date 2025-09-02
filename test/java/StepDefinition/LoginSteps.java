package StepDefinition;

import PagesObjects.HomePage;
import PagesObjects.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Base.BaseClass;
import org.testng.Assert;

public class LoginSteps extends BaseClass {

    HomePage homePage;
    LoginPage loginPage;

    @When("I click on {string} button")
    public void i_click_on_button(String buttonName) {
        switch (buttonName.toLowerCase()) {
            case "signup / login":
                homePage.clickSignupLogin();
                break;
            case "delete account":
                homePage.clickDeleteBtn();
                break;
            case "login":
                loginPage.clickingOnLoginBtn();
                break;
            default:
                throw new IllegalArgumentException("Unknown button: " + buttonName);
        }
    }

    @When("I enter correct email {string} and password {string}")
    public void i_enter_correct_email_and_password(String email, String password) {
        loginPage.enteringEmail(email);
        loginPage.enteringPassword(password);
    }

    @Then("I verify {string} is visible")
    @Then("I verify that {string} is visible")
    public void i_verify_message_is_visible(String message) {
        switch (message.toLowerCase()) {
            case "login to your account":
                Assert.assertTrue(loginPage.isLoginToYourAccountVisible(),
                        "Login to your account message not visible!");
                break;

            case "logged in as username":
                Assert.assertTrue(homePage.isLoggedInAsUser(),
                        "Logged in as username not visible!");
                break;

            case "account deleted!":
                Assert.assertTrue(homePage.isAccountDeletedVisible(),
                        "Account deleted message not visible!");
                break;

            default:
                throw new IllegalArgumentException("Unknown message: " + message);
        }
    }
}
