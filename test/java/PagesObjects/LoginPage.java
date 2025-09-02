package PagesObjects;

import org.example.Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {

    @FindBy(xpath = "//input[@data-qa=\"login-email\"]")
    WebElement email;

    @FindBy(xpath = "//input[@data-qa=\"signup-name\"]")
    WebElement name;

    @FindBy(xpath = "//input[@data-qa=\"login-password\"]")
    WebElement password;

    @FindBy(xpath = "//h2[text() = 'Login to your account']")
    WebElement loginText;

    @FindBy(xpath = "//button[@data-qa=\"login-button\"]")
    WebElement loginBtn;



    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isLoginToYourAccountVisible(){
       return loginText.isDisplayed();
    }

    public void enteringEmail(String emailText){
        email.sendKeys(emailText);
    }

    public void enteringPassword(String passwordText){
        password.sendKeys(passwordText);
    }

    public void clickingOnLoginBtn(){
        loginBtn.click();
    }

    public void enteringName(String nameText){
        name.sendKeys(nameText);
    }


}
