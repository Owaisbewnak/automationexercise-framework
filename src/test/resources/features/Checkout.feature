Feature: End to End Checkout

  Background:
    Given I open the Automation Exercise home page

  Scenario: Full E2E - Register, Add to Cart, Checkout, Payment
    When I register a new user "TestUser" with email and password "Test@1234"
    And I add the first product to the cart
    And I view the cart from the popup
    And I proceed to checkout
    And I place the order with comment "Test order from automation"
    And I pay with name "Test User", card "4111111111111111", cvc "123", expiry month "12", expiry year "2030"
    Then the order should be confirmed