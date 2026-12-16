Feature: Login and Signup

  Background:
    Given I open the Automation Exercise home page

  Scenario: Register a new user successfully
    When I register a new user "TestUser" with email and password "Test@1234"
    Then I should be logged in

  Scenario: Login with valid credentials
    Given I register a new user "TestUser" with email and password "Test@1234"
    And I log out
    When I login with the registered email and password "Test@1234"
    Then I should be logged in

  Scenario: Login with invalid credentials
    When I login with email "invalid@example.com" and password "wrongpass"
    Then I should see a login error