package com.testverse.parabank.tests;

import com.testverse.parabank.api.BankApiClient;
import com.testverse.parabank.base.BaseTest;
import com.testverse.parabank.pages.AccountsOverviewPage;
import com.testverse.parabank.pages.OpenAccountPage;
import com.testverse.parabank.pages.RegisterPage;
import com.testverse.parabank.pages.TransferFundsPage;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.UserData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;

public class UiApiConsistencyTest extends BaseTest {

    private final BankApiClient api = new BankApiClient();

    @Test(description = "After a UI transfer, the API shows the same accounts and balances as the UI")
    public void apiMatchesUiAfterTransfer() {
        WebDriver driver = DriverFactory.getDriver();
        UserData user = UserData.random();

        // Do the banking in the browser.
        new RegisterPage(driver).open().register(user);
        AccountsOverviewPage overview = new AccountsOverviewPage(driver).open();
        String firstAccount = overview.getAccountNumbers().get(0);
        String secondAccount = new OpenAccountPage(driver).open().openAccount("SAVINGS");
        new TransferFundsPage(driver).open().transfer("25", firstAccount, secondAccount);

        // Read what the UI now shows.
        overview.open();
        List<String> uiAccounts = overview.getAccountNumbers();

        // Ask the API for the same customer's data.
        long customerId = api.getCustomerId(user.username(), user.password());
        List<String> apiAccounts = api.getAccountIds(customerId);

        Assert.assertEquals(new HashSet<>(apiAccounts), new HashSet<>(uiAccounts),
                "API and UI list different accounts");
        for (String accountId : uiAccounts) {
            Assert.assertEquals(api.getBalance(customerId, accountId), overview.getBalance(accountId),
                    "Balance mismatch between API and UI for account " + accountId);
        }
    }
}