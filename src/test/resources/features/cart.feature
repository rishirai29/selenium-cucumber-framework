Feature: Shopping cart

  Background:
    Given the user is logged in as a standard user

  Scenario: Add one item to the cart
    When the user adds the backpack to the cart
    Then the cart shows "1" item

  Scenario: Add two items to the cart
    When the user adds the backpack to the cart
    And the user adds the bike light to the cart
    Then the cart shows "2" items

  Scenario: Remove an item from the cart
    When the user adds the backpack to the cart
    And the user removes the backpack from the cart
    Then the cart is empty
