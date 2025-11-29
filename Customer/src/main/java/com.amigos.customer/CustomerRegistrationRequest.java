package com.amigos.customer;

/**
 * @author pc
 **/
public record CustomerRegistrationRequest(
        String firstName,
        String lastName,
        String email) {
}
