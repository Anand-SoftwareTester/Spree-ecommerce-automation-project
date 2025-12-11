package test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.Base_class;
import page.Loginpage;
import utility_pkg.ExtentListener;

@Listeners(utility_pkg.ExtentListener.class)
public class Logintest extends Base_class {

    @Test
    public void clickLoginButton() {

        Loginpage login = new Loginpage(driver);

        login.loginbtn.click();
        ExtentListener.test.info("Clicked on Login button");

        String xl = "C:\\Users\\anand\\OneDrive\\Desktop\\Automation_project\\login_file.xlsx";
        String sheet = "login";

        int rowCount = Excelutils.getRowCount(xl, sheet);
        ExtentListener.test.info("Total rows in Excel: " + rowCount);

        for (int i = 1; i <= rowCount; i++) {

            ExtentListener.test.info("---- Executing LOGIN attempt #" + i + " ----");

            String username = Excelutils.getCellValString(xl, sheet, i, 0);
            ExtentListener.test.info("Username: " + username);

            String password = Excelutils.getCellValString(xl, sheet, i, 1);
            ExtentListener.test.info("Password: " + password);

            login.setvalues(username, password);
            ExtentListener.test.info("Entered username & password");

            login.login();
            ExtentListener.test.info("Clicked Login button");

            String currentURL = driver.getCurrentUrl();
            ExtentListener.test.info("URL after login: " + currentURL);
        }
    }
}
