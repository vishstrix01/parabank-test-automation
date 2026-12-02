package com.testverse.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class AccountsOverviewPage extends BasePage {

    private final By overviewLink = By.linkText("Accounts Overview");
    private final By pageHeading = By.xpath("//h1[normalize-space()='Accounts Overview']");
    private final By accountLinks = By.cssSelector("#accountTable tbody td a");
    private final By logOutLink = By.linkText("Log Out");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Clicks "Accounts Overview" in the left menu.
    public AccountsOverviewPage open() {
        click(overviewLink);
        return this;
    }

    public boolean isLoaded() {
        waitForVisible(pageHeading);
        return isDisplayed(pageHeading);
    }

    // The account table loads a moment after the page, so we wait for it.
    public List<String> getAccountNumbers() {
        return wait.ignoring(StaleElementReferenceException.class).until(d -> {
            List<String> numbers = d.findElements(accountLinks).stream()
                    .map(WebElement::getText)
                    .toList();
            return numbers.isEmpty() ? null : numbers;
        });
    }

    // Reads the Balance column for one account, e.g. "$515.50" becomes 515.50.
    // BigDecimal is used because doubles can't store money exactly.
    public BigDecimal getBalance(String accountId) {
        By balanceCell = By.xpath(
                "//table[@id='accountTable']//tr[td/a[text()='" + accountId + "']]/td[2]");
        String text = getText(balanceCell);
        return new BigDecimal(text.replace("$", "").replace(",", "").trim());
    }

    public void logOut() {
        click(logOutLink);
    }
}