Feature: Authentication

  Scenario: Get authentication token
    Given User has valid credentials
    When User sends login request
    Then Authentication token should be generated
