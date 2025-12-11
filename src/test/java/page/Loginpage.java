package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]/button")
	public
	 WebElement loginbtn;
	@FindBy(xpath="//*[@id=\"user_email\"]")WebElement mail;
	@FindBy(xpath="//*[@id=\"user_password\"]")WebElement pass;
	@FindBy(xpath="//*[@id=\"login-button\"]")WebElement log;

	 public Loginpage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 public void setvalues(String email, String password) {
		    mail.clear();
	        pass.clear();
		    mail.sendKeys(email);
		    pass.sendKeys(password);
		}


		public void login() {
		    log.click();
		}
}
