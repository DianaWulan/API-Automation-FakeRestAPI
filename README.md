# API Automation Testing — FakeRestAPI

[![API Automation CI](https://github.com/DianaWulan/API-Automation-FakeRestAPI/actions/workflows/api-tests.yml/badge.svg)](https://github.com/DianaWulan/API-Automation-FakeRestAPI/actions/workflows/api-tests.yml)

REST API test automation framework built with **Java 17**, **RestAssured**, **Cucumber (BDD)**, **TestNG**, and **Maven**, targeting [FakeRestAPI](https://fakerestapi.azurewebsites.net/).

## Key Capabilities
- **Centralized Configuration:** Environment properties via `src/test/resources/config.properties` and `ConfigReader` (with `-Dbase.url=...` override support).
- **Request Chaining:** End-to-end CRUD flows saving dynamic response fields (`id`) across steps.
- **Contract Testing (JSON Schema Validation):** Automated schema assertions via `src/test/resources/schemas/book-schema.json`.
- **Negative & Performance Assertions:** Validation for `400`/`404` error handling, `Content-Type` headers, and response latency thresholds.
- **CI/CD Ready:** GitHub Actions workflow (`.github/workflows/api-tests.yml`) executing `mvn test` and archiving `target/cucumber-reports.html`.

## Project Structure
```text
.
├── .github/workflows/api-tests.yml
├── pom.xml
└── src/test/
    ├── java/
    │   ├── pages/AllPage.java
    │   ├── runner/TestRunner.java
    │   ├── stepdefinition/AllStep.java
    │   └── utils/ConfigReader.java
    └── resources/
        ├── config.properties
        ├── schemas/book-schema.json
        └── features/FakeRestApi/Activities/
            ├── Activities.feature
            ├── Authors.feature
            ├── Books.feature
            ├── BooksEnhanced.feature
            ├── CoverPhotos.feature
            └── Users.feature
```

## Run Locally
```bash
mvn test
```

Open the generated HTML report at `target/cucumber-reports.html`.
