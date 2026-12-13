package com.mudassir.framework.data;

/** Synthetic test user for Practice Software Testing (Toolshop). Never put real customer data in this project. */
public record TestUser(
        String firstName,
        String lastName,
        String dob,
        String street,
        String houseNumber,
        String city,
        String state,
        String country,
        String postalCode,
        String phone,
        String email,
        String password) {

    public String fullName() {
        return firstName + " " + lastName;
    }
}
