package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registrationpage {

    WebDriver driver;

    @FindBy(css = "form#new_user input#user_email")
    WebElement emailbox;

    @FindBy(css = "form#new_user input#user_password")
    WebElement passbox;

    @FindBy(xpath = "//*[@id=\"user_password_confirmation\"]")
    WebElement confpassbox;

    @FindBy(xpath = "//*[@id=\"new_user\"]/div[4]/input")
    WebElement signupbtn;

    @FindBy(xpath = "//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]/button")
    public WebElement regbtn;

    @FindBy(xpath = "//*[@id=\"login\"]/div/div/a[1]")
    WebElement signuplink;

    public WebDriverWait wait;


    public Registrationpage(WebDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }


    public void accmthd() {
        regbtn.click();
    }


  
    public void signupmthd() {
        signuplink.click();
        waitForSignupForm();   // must wait for signup form to appear
    }


  
    public void waitForSignupForm() {

        // wait until SIGNUP form appears
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("new_user")
        ));

        // wait until LOGIN form disappears
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("form#new_spree_user")
        ));
    }


    public void regvalues(String remail, String rpassword, String confpassword) {

        emailbox.sendKeys(remail);
        passbox.sendKeys(rpassword);
        confpassbox.sendKeys(confpassword);
    }


    public void signupbtnmthd() {
        signupbtn.click();
    }


    

}
