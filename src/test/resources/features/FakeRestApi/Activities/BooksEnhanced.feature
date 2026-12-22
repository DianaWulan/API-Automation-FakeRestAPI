Feature: Books API Contract, Chaining & Negative Cases

  @books-e2e
  Scenario: Create, fetch, update, and delete a Book with schema validation
    Given the FakeRestAPI base URL is configured
    When I send a post request to Books with body {"id": 201,"title": "SDET API Guide","description": "Contract and chaining demo","pageCount": 150,"excerpt": "API quality","publishDate": "2026-01-10T00:00:00Z"}
    Then the response status code is 200
    And the response matches JSON schema "book-schema.json"
    And the response time is less than 5000 ms
    And the response header "Content-Type" contains "application/json"
    And I save response field "id" as "bookId"
    When I send a chained "get" request to "Books/1" with body ""
    Then the response status code is 200
    And the response matches JSON schema "book-schema.json"
    When I send a chained "put" request to "Books/{bookId}" with body {"id": 201,"title": "SDET API Guide Updated","description": "Updated description","pageCount": 180,"excerpt": "Updated","publishDate": "2026-01-10T00:00:00Z"}
    Then the response status code is 200
    And the response output should contain title is SDET API Guide Updated
    When I send a chained "delete" request to "Books/{bookId}" with body ""
    Then the response status code is 200

  @negative
  Scenario Outline: Verify API error handling on invalid requests
    Given the FakeRestAPI base URL is configured
    When I send a <method> request to <endpoint> with body <body>
    Then the response status code is <expectedStatus>
    And the response time is less than 5000 ms

    Examples:
      | method | endpoint     | body                                    | expectedStatus |
      | get    | Books/999999 |                                         | 404            |
      | post   | Books        | {"id": "invalid-int", "title": 12345}   | 400            |
