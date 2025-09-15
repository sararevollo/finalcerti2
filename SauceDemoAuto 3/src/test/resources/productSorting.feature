Feature: Product Sorting

  Background: User should be logged in
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button
    And The home page should be displayed

  Scenario: Sort products by name A to Z (default)
    Then The products should be sorted by name from A to Z

  Scenario: Sort products by name Z to A
    When I select the sort option "Name (Z to A)"
    Then The products should be sorted by name from Z to A

  Scenario: Sort products by price low to high
    When I select the sort option "Price (low to high)"
    Then The products should be sorted by price from low to high

  Scenario: Sort products by price high to low
    When I select the sort option "Price (high to low)"
    Then The products should be sorted by price from high to low