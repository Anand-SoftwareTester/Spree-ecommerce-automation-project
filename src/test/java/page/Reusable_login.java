package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Reusable_login {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]/button")
	public
	 WebElement loginbtn;
	@FindBy(xpath="//*[@id=\"user_email\"]")WebElement emailbox;
	@FindBy(xpath="//*[@id=\"user_password\"]")WebElement passbox;
	@FindBy(xpath="//*[@id=\"login-button\"]")WebElement logbtn;
	public Reusable_login(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	public void reuselogin(String username, String password) {
		loginbtn.click();
		emailbox.sendKeys(username);
		passbox.sendKeys(password);
		logbtn.click();
	}

}
