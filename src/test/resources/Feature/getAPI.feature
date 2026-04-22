Feature: Validate GET API from Postman Echo

  Scenario: Verify GET request returns correct response
    Given I set GET API endpoint
    When I send GET request
    Then I should receive status code 200
    And Response should contain url "https://postman-echo.com/get"
    And Response should contain header "host" with value "postman-echo.com"
