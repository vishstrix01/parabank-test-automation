package com.testverse.parabank.tests;

import com.testverse.parabank.base.BaseTest;
import com.testverse.parabank.pages.AccountsOverviewPage;
import com.testverse.parabank.pages.OpenAccountPage;
import com.testverse.parabank.pages.RegisterPage;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.UserData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class OpenAccountTest extends BaseTest {

    @DataProvider(name = "accountTypes")
    public Object[][] accountTypes() {
        return new Object[][] {
                {"CHECKING"},
                {"SAVINGS"}
        };
    }

    @Test(dataProvider = "accountTypes",
            description = "A customer can open a new account, and it appears in the overview")
    public void customerCanOpenNewAccount(String type) {
        WebDriver driver = DriverFactory.getDriver();
        // Registering also logs the new customer in.
        new RegisterPage(driver).open().register(UserData.random());

        OpenAccountPage openAccountPage = new OpenAccountPage(driver).open();
        String newAccountId = openAccountPage.openAccount(type);

        Assert.assertEquals(openAccountPage.getResultHeading(), "Account Opened!");
        Assert.assertFalse(newAccountId.isBlank(), "New account number was empty");

        List<String> accounts = new AccountsOverviewPage(driver).open().getAccountNumbers();
        Assert.assertEquals(accounts.size(), 2, "Expected the original account plus the new one");
        Assert.assertTrue(accounts.contains(newAccountId),
                "New account " + newAccountId + " not shown in overview: " + accounts);
    }
}