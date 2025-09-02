package StepDefinition;

import PagesObjects.HomePage;
import PagesObjects.LoginPage;
import io.cucumber.java.en.Given;
import org.example.Base.BaseClass;
import org.testng.Assert;

public class CommonSteps extends BaseClass {
    HomePage homePage;
    LoginPage loginPage;

    @Given("I launch the browser")
    public void i_launch_the_browser() {
        launchApp();
        homePage = new HomePage(driver); // initialize after driver is ready
        loginPage = new LoginPage(driver);
    }

    @Given("I navigate to url {string}")
    public void i_navigate_to_url(String url) {
        driver.get(url);
    }

    @Given("I verify that home page is visible successfully")
    public void i_verify_that_home_page_is_visible_successfully() {
        Assert.assertEquals(homePage.isHomePageVisible(), "Automation Exercise");
    }

}
