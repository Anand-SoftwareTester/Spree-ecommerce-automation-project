package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.Base_class;
import page.Homepage;
import page.Orderhistory;
import page.Reusable_login;

public class Orderhistorytest extends Base_class{
	 @Test(priority = 1)
	    @Parameters({"username","password"})
	    public void orderhismthd(String username,String password) throws Exception {
	    	Reusable_login hp = new Reusable_login(driver);
		    hp.reuselogin(username, password);
		    
		    
		    Orderhistory qh = new Orderhistory(driver);
		    qh.openOrderHistory();
		   

  }
	

}
