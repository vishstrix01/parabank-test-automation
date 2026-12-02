package com.testverse.parabank.pages;

import com.testverse.parabank.utils.UserData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By registerLink = By.linkText("Register");
    private final By firstName = By.id("customer.firstName");
    private final By lastName = By.id("customer.lastName");
    private final By address = By.id("customer.address.street");
    private final By city = By.id("customer.address.city");
    private final By state = By.id("customer.address.state");
    private final By zipCode = By.id("customer.address.zipCode");
    private final By phone = By.id("customer.phoneNumber");
    private final By ssn = By.id("customer.ssn");
    private final By username = By.id("customer.username");
    private final By password = By.id("customer.password");
    private final By confirmPassword = By.id("repeatedPassword");
    private final By registerButton = By.cssSelector("input[value='Register']");
    private final By resultTitle = By.cssSelector("#rightPanel h1.title");
    private final By resultMessage = By.cssSelector("#rightPanel p");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // Starts from the home page and opens the registration form.
    public RegisterPage open() {
        click(registerLink);
        waitForVisible(firstName);
        return this;
    }

    public void register(UserData user) {
        type(firstName, user.firstName());
        type(lastName, user.lastName());
        type(address, user.address());
        type(city, user.city());
        type(state, user.state());
        type(zipCode, user.zipCode());
        type(phone, user.phone());
        type(ssn, user.ssn());
        type(username, user.username());
        type(password, user.password());
        type(confirmPassword, user.password());
        click(registerButton);
    }

    public String getResultTitle() {
        return getText(resultTitle);
    }

    public String getResultMessage() {
        return getText(resultMessage);
    }
}