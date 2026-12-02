package com.testverse.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenAccountPage extends BasePage {

    private final By openAccountLink = By.linkText("Open New Account");
    private final By accountType = By.id("type");
    private final By fromAccount = By.id("fromAccountId");
    private final By openButton = By.cssSelector("input[value='Open New Account']");
    private final By resultHeading = By.cssSelector("#openAccountResult h1.title");
    private final By newAccountId = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    // Clicks "Open New Account" in the left menu.
    public OpenAccountPage open() {
        click(openAccountLink);
        waitForVisible(accountType);
        return this;
    }

    // type is "CHECKING" or "SAVINGS". Returns the new account number.
    public String openAccount(String type) {
        new Select(waitForVisible(accountType)).selectByVisibleText(type);
        // The "from account" list loads a moment later, so wait until it has options.
        wait.until(d -> !new Select(d.findElement(fromAccount)).getOptions().isEmpty());
        click(openButton);
        return getText(newAccountId);
    }

    public String getResultHeading() {
        return getText(resultHeading);
    }
}