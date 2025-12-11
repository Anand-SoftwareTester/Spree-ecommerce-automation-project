package page;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reuse_pkg.Waits;

public class Orderhistory {

    WebDriver driver;
    Waits wait;

    @FindBy(css="a[href='/account']")
    WebElement accountIcon;

    @FindBy(xpath="//td//a[contains(@href,'/account/orders')]")
    WebElement orderIdLink;

    public Orderhistory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new Waits(driver);
    }

    public void openOrderHistory() throws Exception {
        wait.waitForClickable(accountIcon).click();
        wait.waitForClickable(orderIdLink).click();
        Thread.sleep(1000);
        File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\anand\\OneDrive\\Desktop\\Selenium_works\\Screenshot\\ fbscreen.png"));
		System.out.println("Screenshot saved ");
    }
}
