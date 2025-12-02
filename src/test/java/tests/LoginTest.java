package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataProviderClass;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviderClass.class)
    public void verifyLogin(String username, String password) {
        LoginPage login = new LoginPage(driver);
        System.out.println("Running login test with: " + username + " | " + password);
         login.login(username,password);
    //  Assert.assertTrue(driver.getTitle() != null);
    }
}
