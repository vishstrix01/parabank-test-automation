package com.testverse.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage extends BasePage {

    private final By transferLink = By.linkText("Transfer Funds");
    private final By amountField = By.id("amount");
    private final By fromAccount = By.id("fromAccountId");
    private final By toAccount = By.id("toAccountId");
    private final By transferButton = By.cssSelector("input[value='Transfer']");
    private final By resultHeading = By.cssSelector("#showResult h1.title");
    private final By amountResult = By.id("amountResult");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    // Clicks "Transfer Funds" in the left menu.
    public TransferFundsPage open() {
        click(transferLink);
        waitForVisible(amountField);
        return this;
    }

    public void transfer(String amount, String fromId, String toId) {
        // The account lists load a moment later, so wait for our accounts to appear.
        waitForOption(fromAccount, fromId);
        waitForOption(toAccount, toId);
        type(amountField, amount);
        new Select(driver.findElement(fromAccount)).selectByVisibleText(fromId);
        new Select(driver.findElement(toAccount)).selectByVisibleText(toId);
        click(transferButton);
    }

    public String getResultHeading() {
        return getText(resultHeading);
    }

    public String getAmountResult() {
        return getText(amountResult);
    }

    private void waitForOption(By dropdown, String optionText) {
        wait.ignoring(StaleElementReferenceException.class).until(d ->
                new Select(d.findElement(dropdown)).getOptions().stream()
                        .anyMatch(option -> option.getText().equals(optionText)));
    }
}