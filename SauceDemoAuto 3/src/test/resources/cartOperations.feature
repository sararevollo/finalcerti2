Feature: Cart Operations

  Background: User should be logged in with products in cart
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    And The home page should be displayed
    And I add the "Sauce Labs Backpack" to the cart
    And I add the "Sauce Labs Bike Light" to the cart

  Scenario: Remove product from cart
    When I click on the cart icon
    And I remove the product "Sauce Labs Backpack" from cart
    Then The product "Sauce Labs Backpack" should not be in the cart

  Scenario: Continue shopping from cart
    When I click on the cart icon
    And I click on continue shopping button
    Then I should be redirected to the home page