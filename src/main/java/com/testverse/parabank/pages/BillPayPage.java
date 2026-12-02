package com.testverse.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class BillPayPage extends BasePage {

    private final By billPayLink = By.linkText("Bill Pay");
    private final By payeeName = By.name("payee.name");
    private final By street = By.name("payee.address.street");
    private final By city = By.name("payee.address.city");
    private final By state = By.name("payee.address.state");
    private final By zipCode = By.name("payee.address.zipCode");
    private final By phone = By.name("payee.phoneNumber");
    private final By payeeAccount = By.name("payee.accountNumber");
    private final By verifyAccount = By.name("verifyAccount");
    private final By amountField = By.name("amount");
    private final By fromAccount = By.name("fromAccountId");
    private final By sendButton = By.cssSelector("input[value='Send Payment']");
    private final By resultHeading = By.cssSelector("#billpayResult h1.title");
    private final By resultPayee = By.cssSelector("#billpayResult #payeeName");
    private final By resultAmount = By.cssSelector("#billpayResult #amount");

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    // Clicks "Bill Pay" in the left menu.
    public BillPayPage open() {
        click(billPayLink);
        waitForVisible(payeeName);
        return this;
    }

    public void payBill(String payee, String payeeAccountNumber, String amount, String fromId) {
        type(payeeName, payee);
        type(street, "1 Utility Lane");
        type(city, "Bengaluru");
        type(state, "Karnataka");
        type(zipCode, "560002");
        type(phone, "08012345678");
        type(payeeAccount, payeeAccountNumber);
        type(verifyAccount, payeeAccountNumber);
        type(amountField, amount);
        waitForOption(fromAccount, fromId);
        new Select(driver.findElement(fromAccount)).selectByVisibleText(fromId);
        click(sendButton);
    }

    public String getResultHeading() {
        return getText(resultHeading);
    }

    public String getResultPayee() {
        return getText(resultPayee);
    }

    public String getResultAmount() {
        return getText(resultAmount);
    }

    private void waitForOption(By dropdown, String optionText) {
        wait.ignoring(StaleElementReferenceException.class).until(d ->
                new Select(d.findElement(dropdown)).getOptions().stream()
                        .anyMatch(option -> option.getText().equals(optionText)));
    }
}