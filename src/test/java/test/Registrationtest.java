package test;

import org.testng.annotations.Test;

import base.Base_class;
import page.Registrationpage;


public class Registrationtest extends Base_class{
	@Test(priority = 1)
	public void homepageclick() {
		Registrationpage obj=new Registrationpage(driver);
		obj.accmthd();
		obj.signupmthd();
		
	}
	
	@Test(priority = 2)
	public void regsection() {
		Registrationpage ob=new Registrationpage(driver);
		ob.regvalues("qwert12332@gmail.com", "Qwerty123","Qwerty123");
		ob.signupbtnmthd();
		
	}

}
