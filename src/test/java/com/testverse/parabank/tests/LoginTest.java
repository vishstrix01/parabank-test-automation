package com.testverse.parabank.tests;

import com.testverse.parabank.base.BaseTest;
import com.testverse.parabank.pages.AccountsOverviewPage;
import com.testverse.parabank.pages.LoginPage;
import com.testverse.parabank.pages.RegisterPage;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.UserData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

   
    private UserData registerAndLogOut() {
        WebDriver driver = DriverFactory.getDriver();
        UserData user = UserData.random();
        new RegisterPage(driver).open().register(user);
        new AccountsOverviewPage(driver).logOut();
        return user;
    }

    @Test(description = "A registered customer can log in and see their accounts")
    public void validUserCanLogin() {
        UserData user = registerAndLogOut();
        WebDriver driver = DriverFactory.getDriver();

        new LoginPage(driver).login(user.username(), user.password());

        AccountsOverviewPage overview = new AccountsOverviewPage(driver);
        Assert.assertTrue(overview.isLoaded(), "Accounts Overview page did not load");
        Assert.assertFalse(overview.getAccountNumbers().isEmpty(), "No accounts shown");
    }

    @Test(description = "A wrong password shows an error")
    public void wrongPasswordShowsError() {
        UserData user = registerAndLogOut();
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.login(user.username(), "WrongPass999");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "The username and password could not be verified.");
    }

    @Test(description = "An unknown username shows an error")
    public void unknownUserShowsError() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.login("nobody" + System.currentTimeMillis(), "Whatever123");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "The username and password could not be verified.");
    }

    @Test(description = "Empty username and password show an error")
    public void emptyCredentialsShowError() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.login("", "");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Please enter a username and password.");
    }
}