Feature: Login functionality

  Background:
    Given user is on the login page

  Scenario: Login with valid credentials
    When user enters username "john" and password "demo"
    And user clicks on login button
    Then user should be logged in successfully
    And user should see welcome message "Welcome John Smith"

  Scenario: Login with invalid credentials
    When user enters username "wrong" and password "wrong"
    And user clicks on login button
    Then user should see an error message "The username and password could not be verified."