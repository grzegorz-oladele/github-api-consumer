package com.example.github_api_consumer.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class OwnerNotFoundException extends RuntimeException {

    private final String message;
}
