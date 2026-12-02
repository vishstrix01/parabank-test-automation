package com.testverse.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

    public void logOut() {
        click(logOutLink);
    }
}