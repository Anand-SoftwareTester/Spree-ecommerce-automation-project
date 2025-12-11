package test;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.Base_class;
import page.Cart_wishpage;
import page.Reusable_login;

public class Cart_wishtest extends Base_class {
	@Test(priority = 1)
	@Parameters({"username","password"})
	public void addToCartTest(String username,String password ) throws Exception {
	 
	    Reusable_login lp = new Reusable_login(driver);
	    lp.reuselogin(username, password);
	   

	    Cart_wishpage cw = new Cart_wishpage(driver);
	    cw.addtocartmthd();
	    cw.wishlistmthd();
	    
	   	}

}
