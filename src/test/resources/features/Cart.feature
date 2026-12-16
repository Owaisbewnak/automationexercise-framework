Feature: Cart Management

  Background:
    Given I open the Automation Exercise home page

  Scenario: Add a product to cart and verify
    When I add the first product to the cart
    And I view the cart from the popup
    Then the cart should contain at least 1 product