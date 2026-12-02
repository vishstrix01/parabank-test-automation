package com.testverse.parabank.tests;

import com.testverse.parabank.api.BankApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

// API-only tests: no browser, so this class does not extend BaseTest.
public class LoginApiTest {

    private final BankApiClient api = new BankApiClient();

    @Test(description = "Login API returns the customer for valid credentials")
    public void loginApiReturnsCustomer() {
        Response response = api.login("john", "demo");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("firstName"), "John");
        Assert.assertEquals(response.jsonPath().getString("lastName"), "Smith");
        Assert.assertTrue(response.jsonPath().getLong("id") > 0, "Customer id should be positive");
    }

    @Test(description = "Login API rejects a wrong password with a client error")
    public void loginApiRejectsWrongPassword() {
        Response response = api.login("john", "WrongPass999");

        System.out.println("Wrong-password response: " + response.statusCode()
                + " " + response.body().asString());
        Assert.assertTrue(response.statusCode() >= 400 && response.statusCode() < 500,
                "Expected a 4xx status but got " + response.statusCode());
    }

    @Test(description = "Accounts API lists accounts that belong to the customer")
    public void accountsApiReturnsCustomersAccounts() {
        long customerId = api.getCustomerId("john", "demo");

        Response response = api.getAccounts(customerId);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertFalse(response.jsonPath().getList("id").isEmpty(), "No accounts returned");
        response.jsonPath().getList("customerId", Long.class).forEach(owner ->
                Assert.assertEquals(owner.longValue(), customerId,
                        "An account belonging to another customer was returned"));
    }
}