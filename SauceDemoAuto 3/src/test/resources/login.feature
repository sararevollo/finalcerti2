Feature: Login to SauceDemo

  Background: Navigate to SauceDemo
    Given I am in sauce demo web page

  Scenario: Successful login with valid credentials
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    Then The home page should be displayed