package com.testverse.parabank.tests;

import com.testverse.parabank.base.BaseTest;
import com.testverse.parabank.pages.RegisterPage;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.UserData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test(description = "A new customer can register and sees the welcome message")
    public void newUserCanRegister() {
        UserData user = UserData.random();

        RegisterPage registerPage = new RegisterPage(DriverFactory.getDriver()).open();
        registerPage.register(user);

        Assert.assertEquals(registerPage.getResultTitle(), "Welcome " + user.username());
        Assert.assertTrue(registerPage.getResultMessage().contains("created successfully"),
                "Expected an account-created message but got: " + registerPage.getResultMessage());
    }
}