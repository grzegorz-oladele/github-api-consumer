# GitHub API Consumer

An application for fetching GitHub user data using the **GitHub REST API v3**.

---

## ⚙️ Technologies

- **Java 21**
- **Spring Boot 3.5.4**
- **Maven**
- **Spring Cloud OpenFeign**

---

## 📌 Endpoint

| Method | Path             | Description                                                          |
|--------|------------------|----------------------------------------------------------------------|
| GET    | `/owner/{owner}` | Returns basic information about the GitHub user with login `{owner}` |

### Example usage with `curl`

```bash
curl http://localhost:8080/owner/octocat
```

### Sample JSON response
```json
[
    {
        "repoName": "First repo",
        "ownerLogin": "octocat",
        "branches": [
            {
                "name": "main",
                "commit": {
                    "sha": "a7f71c08bd740e1ef2fd52e0f042223d30d283fe"
                }
            }
        ]
    }
]
```

### 🧪 Running tests
```bash
./mvnw clean test
```

### 🚀 Building and running the application
```bash
./mvnw clean install
java -jar target/github-api-consumer-0.0.1-SNAPSHOT.jar
```
After starting, the application listens on localhost:8080.

### 🔐 GitHub API token configuration
GitHub API requires an Authorization header with a personal token.
In the file: *src/main/resources/application.yaml* replace the value of *header.authorization:* ***Bearer github_pat_xxxxxx***

### 🔧 How to generate a GitHub token
1. Log in to GitHub → Settings 
2. Go to Developer settings → Personal access tokens
3. Click Generate new token (classic) 
4. Select permissions, e.g., read:user 
5. Generate the token and use it in the configuration as: Bearer github_pat_XXXXXXXXXXXX

