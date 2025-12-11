package page;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import reuse_pkg.Waits;

public class Productpage {

    WebDriver driver;
    private Waits waits;

    @FindBy(id="open-search") WebElement searchIcon;
    @FindBy(id="q") WebElement searchBar;
    @FindBy(xpath="//*[@id=\"products_list\"]/div[1]/div/div[1]/button") WebElement filter;
    @FindBy(xpath="//*[@id=\"slideover-filters\"]/form/nav/div[1]/div[1]/a") WebElement availabilty;
    @FindBy(xpath="//*[@id=\"slideover-filters\"]/form/nav/div[1]/div[1]/div/ul/li[1]/label/input") WebElement stock;
    @FindBy(xpath="//*[@id=\"filter_taxon_175\"]") WebElement fashon;
    @FindBy(xpath="//*[@id=\"slideover-filters\"]/form/nav/div[1]/div[6]/a") WebElement size;
    @FindBy(xpath="//*[@id=\"filter_options_size_m\"]") WebElement medium;
    @FindBy(xpath="//*[@id=\"slideover-filters\"]/form/nav/div[2]/button") WebElement applybtn;
//    @FindBy(xpath="//a[starts-with(@id,'product-')]") WebElement product;
   
    public Productpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        waits = new Waits(driver);
    }
    
    public void searchmthd() {
        searchIcon.click();
        searchBar.sendKeys("shirt", Keys.ENTER);
        
    }
    public void filtermthd() {
    	waits.waitForClickable(filter).click();
        waits.waitForClickable(availabilty).click();
        waits.waitForClickable(stock).click();
        waits.waitForClickable(fashon).click();

        waits.safeClick(size);
        waits.safeClick(medium);

        waits.waitForClickable(applybtn).click();
//        product.click();
        
       
    	
    }
}

