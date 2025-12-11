package test;

import org.testng.annotations.Test;

import base.Base_class;
import page.Productpage;

public class producttest extends Base_class {

    @Test
    public void search()  {
        Productpage obj = new Productpage(driver);
        obj.searchmthd();
        obj.filtermthd();
        
    }
}
