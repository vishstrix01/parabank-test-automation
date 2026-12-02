package com.testverse.parabank.api;

import com.testverse.parabank.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.config.JsonPathConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

public class BankApiClient {

    // Read numbers from JSON as BigDecimal, so money values stay exact.
    private static final JsonPathConfig MONEY_SAFE =
            new JsonPathConfig(JsonPathConfig.NumberReturnType.BIG_DECIMAL);

    private RequestSpecification request() {
        return RestAssured.given()
                .baseUri(ConfigReader.get("api.base.url"))
                .accept(ContentType.JSON);
    }

    // GET /login/{username}/{password}
    public Response login(String username, String password) {
        return request()
                .pathParam("username", username)
                .pathParam("password", password)
                .get("/login/{username}/{password}");
    }

    public long getCustomerId(String username, String password) {
        Response response = login(username, password);
        response.then().statusCode(200);
        return response.jsonPath().getLong("id");
    }

    // GET /customers/{customerId}/accounts
    public Response getAccounts(long customerId) {
        return request()
                .pathParam("customerId", customerId)
                .get("/customers/{customerId}/accounts");
    }

    public List<String> getAccountIds(long customerId) {
        Response response = getAccounts(customerId);
        response.then().statusCode(200);
        return response.jsonPath().getList("id", Object.class).stream()
                .map(String::valueOf)
                .toList();
    }

    public BigDecimal getBalance(long customerId, String accountId) {
        Response response = getAccounts(customerId);
        response.then().statusCode(200);
        List<Map<String, Object>> accounts = response.jsonPath(MONEY_SAFE).getList("$");
        for (Map<String, Object> account : accounts) {
            if (String.valueOf(account.get("id")).equals(accountId)) {
                return new BigDecimal(String.valueOf(account.get("balance")))
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }
        throw new IllegalStateException("Account " + accountId + " not found for customer " + customerId);
    }
}