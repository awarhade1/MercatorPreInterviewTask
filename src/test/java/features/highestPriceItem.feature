Feature: Select Highest Price Item

  Scenario: Add highest price item to the cart
    Given I am on the SauceDemo login page
    When I enter username "standard_user"
    And I enter password "secret_sauce"
    And I click on the login button
    And I add the highest price item to the cart
    And I go to the cart page
    Then the highest price item should be present in the cart
