Feature: User Management

  Scenario: Create new user
    Given Authentication token is available
    When User sends request to create a new user
    Then Response status code should be 201
