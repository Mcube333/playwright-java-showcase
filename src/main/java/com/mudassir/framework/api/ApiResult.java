package com.mudassir.framework.api;

import com.fasterxml.jackson.databind.JsonNode;

/** Wraps the HTTP status code and parsed JSON response body from the Toolshop API. */
public record ApiResult(int httpStatus, JsonNode body) {

    public String error() {
        return body.path("error").asText("");
    }

    public String message() {
        return body.path("message").asText("");
    }
}
