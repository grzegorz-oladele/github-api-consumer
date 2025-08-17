package com.example.github_api_consumer.feign;

import com.example.github_api_consumer.dto.BranchDto;
import com.example.github_api_consumer.dto.RepositoryDto;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(url = "${github.url}", name = "githubApiConsumer")
public interface GithubFeignClient {

    @GetMapping("/users/{owner}/repos")
    List<RepositoryDto> getReposByOwner(@PathVariable("owner") String owner,
        @RequestHeader("Authorization") String authorizationHeader,
        @RequestHeader("User-Agent") String userAgent);

    @GetMapping("/repos/{owner}/{repo}/branches")
    List<BranchDto> getBranches(@PathVariable("owner") String owner,
        @PathVariable("repo") String repo,
        @RequestHeader("Authorization") String authorizationHeader,
        @RequestHeader("User-Agent") String userAgent);

}
