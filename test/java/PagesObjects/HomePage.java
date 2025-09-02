package PagesObjects;

import org.example.Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BaseClass {

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement signupLoginBtn;

    @FindBy(xpath = "//li/a[contains(text(),'Logged in as')]")
    WebElement userName;

    @FindBy(linkText = " Delete Account")
    WebElement deleteAccountLink;

    @FindBy(xpath = "//b[text()='Account Deleted!']")
    WebElement accountDeleteText;

    @FindBy(xpath = "//h2[text()='New User Signup!']")
    WebElement newUserText;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String isHomePageVisible() {
        return driver.getTitle();
    }

    public void clickSignupLogin() {
        signupLoginBtn.click();
    }

    public boolean isLoggedInAsUser(){
        return userName.isDisplayed();
    }

    public void clickDeleteBtn(){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(deleteAccountLink))
                .click();
    }

    public boolean isAccountDeletedVisible(){
        return  accountDeleteText.isDisplayed();
    }

    public boolean isNewUserTextVisible(){
        return newUserText.isDisplayed();
    }

}
