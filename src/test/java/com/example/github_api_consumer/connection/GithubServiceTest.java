package com.example.github_api_consumer.connection;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.github_api_consumer.response.RepositoryResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest
@AutoConfigureMockMvc
class GithubServiceTest {

    private static final String REPO_URL = "/users/testuser/repos";
    private static final String BRANCHES_URL = "/repos/testuser/repo1/branches";
    private static final int WIREMOCK_PORT = 8089;
    private static final String WIREMOCK_HOST = "localhost";
    private static final String CONTENT_TYPE_KEY = "Content-Type";
    private static final String CONTENT_TYPE_VALUE = "application/json";
    private WireMockServer wireMockServer;

    @Autowired
    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setupWireMock() {
        wireMockServer = new WireMockServer(WireMockConfiguration.wireMockConfig()
            .port(WIREMOCK_PORT)
        );
        wireMockServer.start();
        String repoList = Fixtures.getListOfResponse();
        String branchList = Fixtures.getListOfBranch();

        configureFor(WIREMOCK_HOST, WIREMOCK_PORT);

        stubFor(get(urlPathEqualTo(REPO_URL))
            .willReturn(aResponse()
                .withHeader(CONTENT_TYPE_KEY, CONTENT_TYPE_VALUE)
                .withBody(repoList)));

        stubFor(get(urlPathEqualTo(BRANCHES_URL))
            .willReturn(aResponse()
                .withHeader(CONTENT_TYPE_KEY, CONTENT_TYPE_VALUE)
                .withBody(branchList)));
    }

    @AfterEach
    void teardownWireMock() {
        wireMockServer.stop();
    }

    @Test
    void testGetListOfRepoByOwner() throws Exception {
        //given
        String owner = "testuser";

        //when
        var responseAsString = mockMvc.perform(
                MockMvcRequestBuilders.get(String.format("/owner/%s", owner)))
            .andDo(print())
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();


        var response = objectMapper.readValue(responseAsString, new TypeReference<List<RepositoryResponse>>() {
        });

        //        //then
        assertEquals(1, response.size());

        RepositoryResponse repo1Response = response.getFirst();
        assertEquals("repo1", repo1Response.repoName());
        assertEquals(owner, repo1Response.ownerLogin());
        assertEquals(2, repo1Response.branches().size());
        assertTrue(repo1Response.branches()
            .stream()
            .anyMatch(branch -> branch.name().equals("main")));
        assertTrue(repo1Response.branches()
            .stream()
            .anyMatch(branch -> branch.name().equals("dev")));
    }
}