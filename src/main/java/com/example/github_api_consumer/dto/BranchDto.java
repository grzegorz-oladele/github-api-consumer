package com.example.github_api_consumer.dto;

public record BranchDto(
    String name,
    CommitDto commit
) {
}
