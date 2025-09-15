Feature: Product Detail View

  Background: User should be logged in
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    And The home page should be displayed

  Scenario: View product details
    When I click on the product "Sauce Labs Backpack"
    Then The product detail page should be displayed
    And The product details should show name, description and price