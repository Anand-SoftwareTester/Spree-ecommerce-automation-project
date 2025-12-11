package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;

import reuse_pkg.Waits;

public class Cart_wishpage {
	WebDriver driver;
	 private Waits waits;
	@FindBy(xpath="//*[@id=\"product-308\"]/div[1]/div/div/figure/img[1]")WebElement productimg;
	@FindBy(xpath="//*[@id=\"product-variant-picker\"]/fieldset[2]/div/div[1]/button")WebElement sizebtn;
	@FindBy(xpath="//*[@id=\"product-variant-picker\"]/fieldset[2]/div/div[2]/div/label[2]")WebElement mediumsize;
	@FindBy(xpath="//*[@id=\"block-40851\"]/div/div/button[2]")WebElement countplus;
	@FindBy(xpath="//*[@id=\"block-40852\"]/div/div[1]/button")WebElement addcartbtn;
	@FindBy(xpath="//*[@id=\"slideover-cart\"]/div[1]/button")WebElement cartclose;
	@FindBy(xpath = "//button[@data-wished-item-target='add']")
	WebElement wishsign;

	@FindBy(xpath="//*[@id=\"wishlist-icon\"]")WebElement wishlistbtn;
	@FindBy(xpath="//*[@id=\"wished_item_394\"]/div[1]/figure/img[1]")WebElement productdis;// displaymethod kodkkanam
	
    public Cart_wishpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        waits = new Waits(driver);
    }
    

    public void addtocartmthd() {
    	
    	waits.waitForClickable(productimg).click();

    	waits.waitForClickable(sizebtn).click();
    	waits.waitForClickable(mediumsize).click();
    	//waits.waitForClickable(countplus).click();
    	waits.waitForClickable(addcartbtn).click();
    	waits.waitForClickable(cartclose).click();   }
   public void wishlistmthd() throws Exception {
//    	waits. scrollTo(wishsign);
        waits.waitForClickable(wishsign).click();
        waits.waitForClickable(wishlistbtn).click();
        Thread.sleep(2000);
      
    	
    }

   

	
}
