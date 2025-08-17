package com.example.github_api_consumer.exception;

public record ErrorResponse(
    int status,
    String message
) {
}
