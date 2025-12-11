package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reuse_pkg.Waits;

public class Checkoutpage {

    WebDriver driver;
    private Waits waits;

    @FindBy(xpath = "//*[@id='cart-pane-link']") WebElement cartbtn;

    @FindBy(xpath = "//a[@data-cart-target='checkoutButton']")WebElement Checkoutbtn;

    @FindBy(xpath = "//*[@id='checkout_form_address']/div[2]/button") WebElement save1;

    @FindBy(xpath = "//input[@id='shipping-rate-22557']")WebElement checkbox;

    @FindBy(xpath = "//*[@id='edit_order_11167']/div[2]/div/button") WebElement save2;

    @FindBy(id = "Field-numberInput") WebElement cardno;

    @FindBy(id = "Field-expiryInput")WebElement expiry;

    @FindBy(id = "Field-cvcInput")WebElement cvv;
    @FindBy(xpath = "//*[@id=\"Field-linkEmailInput\"]") WebElement em;
    @FindBy(xpath = "//*[@id=\"Field-linkMobilePhoneInput\"]") WebElement ph;
    @FindBy(xpath = "//*[@id=\"Field-linkLegalNameInput\"]") WebElement fnln;
    @FindBy(xpath = "//*[@id=\"checkout-payment-submit\"]") WebElement pay;

    public Checkoutpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        waits = new Waits(driver);
    }

    public void checoutmthd() {

        waits.waitForClickable(cartbtn).click();
        waits.waitForVisibility(Checkoutbtn).click();
    }

   
    public void cardtmthd(String cardnumber, String expirydate, String cvvno) throws Exception {

        
        waits.waitForPresence(By.id("checkout_payment_methods"));

       
        waits.waitForPresence(By.cssSelector("iframe[src*='elements-inner-payment']"));

   
        WebElement frame = driver.findElement(
                By.cssSelector("iframe[src*='elements-inner-payment']")
        );
        driver.switchTo().frame(frame);

       
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", cardno);

      
        waits.waitForVisibility(cardno);
        cardno.clear();
        cardno.sendKeys(cardnumber);

        
        waits.waitForVisibility(expiry);
        expiry.sendKeys(expirydate);

       
        waits.waitForVisibility(cvv);
        cvv.sendKeys(cvvno);
        
        waits.waitForVisibility(em);
        em.sendKeys("qwerty@gmail.com");
        
        waits.waitForVisibility(ph);
        ph.sendKeys("12345678910");
        
        waits.waitForVisibility(fnln);
        fnln.sendKeys("qwert qwert");

       
        driver.switchTo().defaultContent();
        waits.waitForClickable(pay).click();
        Thread.sleep(2000);
        
    }
}
