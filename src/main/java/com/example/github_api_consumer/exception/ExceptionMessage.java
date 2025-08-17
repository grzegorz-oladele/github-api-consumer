package com.example.github_api_consumer.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExceptionMessage {

    OWNER_NOT_FOUND_MESSAGE("Owner with name %s not found");

    private final String message;
}
