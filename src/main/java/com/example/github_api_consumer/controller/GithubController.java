package com.example.github_api_consumer.controller;

import com.example.github_api_consumer.response.RepositoryResponse;
import com.example.github_api_consumer.service.GithubService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GithubController {

    private final GithubService githubService;

    @GetMapping("/owner/{owner}")
    List<RepositoryResponse> getResponse(@PathVariable("owner") String owner) {
        return githubService.getListOfRepoByOwner(owner);
    }
}
