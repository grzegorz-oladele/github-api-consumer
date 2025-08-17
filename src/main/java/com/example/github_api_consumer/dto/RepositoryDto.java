package com.example.github_api_consumer.dto;

public record RepositoryDto(
    String name,
    OwnerDto owner,
    boolean fork,
    String branches_url

) {
}
