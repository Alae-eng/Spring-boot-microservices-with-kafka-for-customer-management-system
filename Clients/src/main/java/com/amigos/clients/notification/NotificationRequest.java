package com.amigos.clients.notification;

import com.fasterxml.jackson.annotation.JsonProperty;

public record NotificationRequest(
        @JsonProperty("toCustomerId")
        Integer toCustomerId,

        @JsonProperty("toCustomerEmail")
        String toCustomerEmail,

        @JsonProperty("message")
        String message
) {}