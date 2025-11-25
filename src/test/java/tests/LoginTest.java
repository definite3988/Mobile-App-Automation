package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        LoginPage login = new LoginPage(driver);

        login.enterUsername("demo@user.com");
        login.enterPassword("Password123");
        login.tapLogin();

        System.out.println("Login test executed successfully.");
    }
}
