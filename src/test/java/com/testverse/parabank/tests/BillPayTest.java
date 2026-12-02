package com.testverse.parabank.tests;

import com.testverse.parabank.base.BaseTest;
import com.testverse.parabank.pages.AccountsOverviewPage;
import com.testverse.parabank.pages.BillPayPage;
import com.testverse.parabank.pages.RegisterPage;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.UserData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.math.BigDecimal;

public class BillPayTest extends BaseTest {

    @DataProvider(name = "bills")
    public Object[][] bills() {
        return new Object[][] {
                {"Bescom Electricity", "10001", "75.25"},
                {"BWSSB Water", "10002", "30.00"},
                {"Gas Agency", "10003", "120.50"}
        };
    }

    @Test(dataProvider = "bills",
            description = "Paying a bill shows a confirmation and reduces the balance by the bill amount")
    public void payingBillReducesBalance(String payee, String payeeAccount, String amountText) {
        WebDriver driver = DriverFactory.getDriver();
        BigDecimal amount = new BigDecimal(amountText);

        // Set up: a new customer, and their starting balance.
        new RegisterPage(driver).open().register(UserData.random());
        AccountsOverviewPage overview = new AccountsOverviewPage(driver).open();
        String accountId = overview.getAccountNumbers().get(0);
        BigDecimal balanceBefore = overview.getBalance(accountId);

        // Pay the bill.
        BillPayPage billPay = new BillPayPage(driver).open();
        billPay.payBill(payee, payeeAccount, amountText, accountId);
        Assert.assertEquals(billPay.getResultHeading(), "Bill Payment Complete");
        Assert.assertEquals(billPay.getResultPayee(), payee);
        Assert.assertEquals(billPay.getResultAmount(), "$" + amountText);

        // Check the balance went down by exactly the bill amount.
        overview.open();
        overview.getAccountNumbers();
        Assert.assertEquals(overview.getBalance(accountId), balanceBefore.subtract(amount),
                "Balance was not reduced by the bill amount");
    }
}