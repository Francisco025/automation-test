Feature: SauceDemo Tests

  Scenario: Successful Purchase Flow
    Given I am on the SauceDemo login page
    When I log in with the username and password
    And I add the "Sauce Labs Backpack" to the cart
    And I add the "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart icon should show "2" items
    When I proceed to checkout and fill in the details "Francisco", "Monteiro", and "12345"
    And I complete the purchase
    Then I should see the success message "Thank you for your order!"

  Scenario: Invalid Login
    Given I am on the SauceDemo login page
    When I log in with invalid credentials "wrong_user" and "wrong_pass"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"
    And I should remain on the login page

  Scenario: Remove Item from Cart
    Given I am on the SauceDemo login page
    When I log in with the username and password
    And I add the "Sauce Labs Backpack" to the cart
    Then the cart icon should show "1" items
    When I remove the "Sauce Labs Backpack" from the cart
    Then the cart should be empty