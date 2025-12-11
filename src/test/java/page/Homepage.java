package page;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.Select;

import reuse_pkg.Waits;

import java.util.List;

public class Homepage {

    WebDriver driver;
    Actions act;
    Waits wait;
@FindBy(xpath="//*[@id=\"site-logo\"]/img")WebElement logo;
@FindBy(xpath="//*[@id=\"block-37887\"]")WebElement hoverfashion;
@FindBy(xpath="//*[@id=\"block-37887\"]/div/div/div/div[3]/div[2]/a")WebElement watches;
@FindBy(xpath="//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[1]/button")WebElement change;
@FindBy(xpath="//*[@id=\"switch_to_currency\"]")WebElement firstdrop;
@FindBy(xpath="//*[@id=\"switch_to_locale\"]")WebElement seconddrop;
@FindBy(xpath="//*[@id=\"settings_modal\"]/div/div/form/input[3]")WebElement changesave;
@FindBy(xpath="//*[@id=\"section-21057\"]/header/nav/div/div/div[3]/div[2]/button")WebElement loginbtn;
@FindBy(xpath="/html/body/div[3]/div[2]/table/tbody/tr/td[1]/a")WebElement productid;
    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
       act =new Actions(driver);
       wait = new Waits(driver); 
    }

    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }
    public void hoverandclick() {
        act.moveToElement(hoverfashion).perform();
        wait.waitForClickable(watches);
        watches.click();
    }
    
    public void dropdown() {
    	wait.waitForClickable(change);
    	change.click();
    	Select s1=new Select(firstdrop);
    	s1.selectByIndex(1);
    	Select s2=new Select(seconddrop);
    	s2.selectByIndex(0);
    	wait.waitForClickable(changesave);
    	changesave.click();
    }
   

}



