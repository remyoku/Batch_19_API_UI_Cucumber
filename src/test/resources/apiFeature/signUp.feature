Feature: User Tests


  Scenario Outline: Register New User
    When The user creates a new user with a POST request with "<name>" and "<email>" and "<password>" and "<about>" and "<terms>"
    Then The user verifies that the status code is <statusCode>
    And The user verifies that the response body contains "<content>"
    And The compiler gets token and user_id
    Examples:
      | name          | email                   | password | about         | terms | statusCode | content |
      | Fazilet Hanim | fazilet211334@gmail.com | Test.123 | From Istanbul | 8     | 200        | token   |