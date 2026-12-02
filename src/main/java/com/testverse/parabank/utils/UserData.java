package com.testverse.parabank.utils;

public record UserData(
        String firstName,
        String lastName,
        String address,
        String city,
        String state,
        String zipCode,
        String phone,
        String ssn,
        String username,
        String password) {

    // Builds a new fake customer every time, with a unique username.
    public static UserData random() {
        String unique = String.valueOf(System.currentTimeMillis());
        return new UserData(
                "Vishal",
                "Tester",
                "12 MG Road",
                "Bengaluru",
                "Karnataka",
                "560001",
                "9876543210",
                "111-22-3333",
                "user" + unique,
                "Test@1234");
    }
}