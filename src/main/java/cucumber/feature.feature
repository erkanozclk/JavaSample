Feature: Sample Feature File


  Scenario: Sample scenario
    Given The user is on login page
    When The user login to application "username" and "password"
    Then The user should be navigate to Dashboard
    And The user should verify logo