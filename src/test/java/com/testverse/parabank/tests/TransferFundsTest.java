package com.testverse.parabank.tests;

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

import java.math.BigDecimal;

public class TransferFundsTest extends BaseTest {

    @Test(description = "Transferring money moves the exact amount between two accounts")
    public void transferMovesMoneyBetweenAccounts() {
        WebDriver driver = DriverFactory.getDriver();
        BigDecimal amount = new BigDecimal("50.00");

        // Set up: a new customer with two accounts.
        new RegisterPage(driver).open().register(UserData.random());
        AccountsOverviewPage overview = new AccountsOverviewPage(driver).open();
        String fromId = overview.getAccountNumbers().get(0);
        String toId = new OpenAccountPage(driver).open().openAccount("SAVINGS");

        // Balances before the transfer.
        overview.open();
        overview.getAccountNumbers();
        BigDecimal fromBefore = overview.getBalance(fromId);
        BigDecimal toBefore = overview.getBalance(toId);

        // Do the transfer.
        TransferFundsPage transferPage = new TransferFundsPage(driver).open();
        transferPage.transfer(amount.toPlainString(), fromId, toId);
        Assert.assertEquals(transferPage.getResultHeading(), "Transfer Complete!");
        Assert.assertEquals(transferPage.getAmountResult(), "$50.00");

        // Balances after the transfer.
        overview.open();
        overview.getAccountNumbers();
        BigDecimal fromAfter = overview.getBalance(fromId);
        BigDecimal toAfter = overview.getBalance(toId);

        Assert.assertEquals(fromAfter, fromBefore.subtract(amount),
                "Source account was not reduced by the transfer amount");
        Assert.assertEquals(toAfter, toBefore.add(amount),
                "Destination account was not increased by the transfer amount");
    }
}