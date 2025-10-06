Feature: User API CRUD operations

  Scenario: Get user details
    Given I send a GET request to "/users/1"
    Then the response status code should be 200

  Scenario: Create a new user
    Given I send a POST request to "/users" with body:
      """
      {
        "name": "Monika",
        "job": "Engineer"
      }
      """
    Then the response status code should be 201

  Scenario: Update user details
    Given I send a PUT request to "/users/1" with body:
      """
      {
        "name": "Monika",
        "job": "QA Engineer"
      }
      """
    Then the response status code should be 200

  Scenario: Delete user
    Given I send a DELETE request to "/users/1"
    Then the response status code should be 204
