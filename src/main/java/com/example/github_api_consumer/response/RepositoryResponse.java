package com.example.github_api_consumer.response;

import com.example.github_api_consumer.dto.BranchDto;
import java.util.List;

public record RepositoryResponse(
    String repoName,
    String ownerLogin,
    List<BranchDto> branches
) {
}
