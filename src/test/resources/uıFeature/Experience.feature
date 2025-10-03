Feature: Compare API and UI Experience

  @wip
  Scenario Outline: API-UI Experiences Check
    When The user creates a new experience with POST request with "<job>" "<company>" "<location>" "<fromdate>" "<todate>" "<current>" "<description>"
    Then The user verifies that the status code is <statusCode>
    When The user creates a GET a request to get added experience
    Then The user verifies that the status code is <statusCode>
    And The user verifies that job as "<job>" and company as "<company>"
    When The user is on the Profile Page
    Then The user verifies that the UI experience and API experience match by using "<job>"
    Examples:
      | job          | company     | location | fromdate   | todate     | current | description | statusCode |
      | Math Teacher | Ekol School | Landon   | 2000-10-12 | 2010-02-15 | false   | Nice job    | 200        |