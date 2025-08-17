package com.example.github_api_consumer.service;

import com.example.github_api_consumer.feign.GithubFeignClient;
import com.example.github_api_consumer.dto.BranchDto;
import com.example.github_api_consumer.exception.ExceptionMessage;
import com.example.github_api_consumer.exception.OwnerNotFoundException;
import com.example.github_api_consumer.response.RepositoryResponse;
import com.example.github_api_consumer.dto.RepositoryDto;
import feign.FeignException;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GithubService {

    private static final String USER_AGENT = "github-api-consumer";

    private final GithubFeignClient githubFeignClient;

    @Value("${header.authorization}")
    private String authorizationHeader;

    @Value("${thread.pool.size}")
    private int threadPoolSize;

    private ExecutorService executor;

    @PostConstruct
    void init() {
        executor = Executors.newFixedThreadPool(threadPoolSize);
    }

    public List<RepositoryResponse> getListOfRepoByOwner(String owner) {
        CompletableFuture<List<RepositoryDto>> reposFuture = CompletableFuture.supplyAsync(
            () -> getReposByOwner(owner), executor);

        return reposFuture.thenCompose(repos -> {
                List<CompletableFuture<RepositoryResponse>> futures = repos.stream()
                    .filter(repo -> !repo.fork())
                    .map(repo -> CompletableFuture.supplyAsync(() -> {
                        List<BranchDto> branches = getBranchesByOwnerAndRepo(owner, repo.name());
                        return new RepositoryResponse(repo.name(), repo.owner().login(), branches);
                    }, executor))
                    .toList();

                CompletableFuture<Void> allDone = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));

                return allDone.thenApply(value ->
                    futures.stream()
                        .map(CompletableFuture::join)
                        .toList());
            })
            .join();
    }

    private List<RepositoryDto> getReposByOwner(String owner) {
        try {
            return githubFeignClient.getReposByOwner(owner, authorizationHeader, USER_AGENT);
        } catch (FeignException.NotFound e) {
            throw new OwnerNotFoundException(
                String.format(ExceptionMessage.OWNER_NOT_FOUND_MESSAGE.getMessage(), owner));
        }
    }

    private List<BranchDto> getBranchesByOwnerAndRepo(String owner, String repo) {
        return githubFeignClient.getBranches(
            owner,
            repo,
            authorizationHeader,
            USER_AGENT);
    }
}
