package com.example.github_api_consumer.connection;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Fixtures {

    static String getListOfResponse() {
        return """
            [
              {
                "name": "repo1",
                "fork": false,
                "owner": {
                  "login": "testuser"
                }
              },
              {
                "name": "repo2",
                "fork": true,
                "owner": {
                  "login": "testuser"
                }
              }
            ]
            """;
    }

    static String getListOfBranch() {
        return """
                    [
                      {"name": "main"},
                      {"name": "dev"}
                    ]
                    """;
    }
}
