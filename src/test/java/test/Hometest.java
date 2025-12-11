package test;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.Base_class;
import page.Homepage;
import page.Reusable_login;

public class Hometest extends Base_class {

    @Test(priority = 1)
    public void testHeaderElements() {

        Homepage home = new Homepage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "Logo is NOT displayed!");
        home.hoverandclick();
        home.dropdown();
      

    }
   
}
