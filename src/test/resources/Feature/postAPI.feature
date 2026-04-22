Feature: Validate POST API from Postman Echo

  Scenario: Verify POST request returns correct response
    Given I set POST API endpoint
    When I send POST request with body
      """
      {
        "name": "Add your name in the body"
      }
      """
    Then I should receive POST status code 200
    And Response from POST should contain url "https://postman-echo.com/post"
    And Response from POST should contain json field "name" with value "Add your name in the body"
    And Response from POST should contain header "host" with value "postman-echo.com"
