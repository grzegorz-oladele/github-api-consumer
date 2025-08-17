# GitHub API Consumer

Aplikacja służąca do pobierania danych o użytkownikach GitHuba z wykorzystaniem **GitHub REST API v3**.

---

## ⚙️ Technologie

- **Java 21**
- **Spring Boot 3.5.4**
- **Maven**
- **Spring Cloud OpenFeign**

---

## 📌 Endpoint

| Metoda | Ścieżka          | Opis                                                         |
|--------|-----------------|--------------------------------------------------------------|
| GET    | `/owner/{owner}` | Zwraca podstawowe dane o użytkowniku GitHub o loginie `{owner}` |

### Przykładowe użycie z `curl`

```bash
curl http://localhost:8080/owner/octocat
```

### Przykładowa odpowiedź JSON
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

### 🧪 Uruchamianie testów
```bash
./mvnw clean test
```

### 🚀 Budowanie i uruchamianie aplikacji
```bash
./mvnw clean install
java -jar target/github-api-consumer-0.0.1-SNAPSHOT.jar
```
Po uruchomieniu aplikacja nasłuchuje na localhost:8080

### 🔐 Konfiguracja tokena GitHub API
GitHub API wymaga nagłówka Authorization z tokenem prywatnym.  
W pliku: *src/main/resources/application.yaml* zastąp wartość zmiennej *header.authorization:* ***Bearer github_pat_xxxxxx***

### 🔧 Jak wygenerować token na GitHubie
1. Zaloguj się na GitHub → Settings  
2. Przejdź do Developer settings → Personal access tokens  
3. Kliknij Generate new token (classic)  
4. Zaznacz uprawnienia np. read:user  
5. Wygeneruj token i użyj go w konfiguracji w postaci: Bearer github_pat_XXXXXXXXXXXX  

