package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.Base_class;
import page.Checkoutpage;
import page.Reusable_login;

public class Checkouttest extends Base_class {

    @Test(priority = 1)
    @Parameters({"username","password","cardNumber", "expiryDate", "cvv"})
    public void checkoutttt(String username ,String password ,String cardNumber, String expiryDate, String cvv) throws Exception {

//        String username = "qwerty1@gmail.com";
//        String password = "12345678910";

        Reusable_login lp = new Reusable_login(driver);
        lp.reuselogin(username, password);

        Checkoutpage cp = new Checkoutpage(driver);
        cp.checoutmthd();
       cp.cardtmthd(cardNumber, expiryDate, cvv);
    }
}
