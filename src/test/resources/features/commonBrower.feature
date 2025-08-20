Feature: SauceDemo Application - E2E Scenarios
  As a user of the SauceDemo application
  I want to login, add products to cart, remove them, and checkout
  So that I can validate end-to-end shopping functionality

  Scenario: Successful Login with valid credentials
    Given I am on the SauceDemo login page
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the Products page

  Scenario Outline: Login with invalid credentials
    Given I am on the SauceDemo login page
    When I login with username "<username>" and password "<password>"
    Then I should see an error message "<error_message>"

    Examples:
      | username        | password     | error_message                                               |
      | standard_user   | wrong_pass   | Epic sadface: Username and password do not match any user   |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.         |

  Scenario: Add product to the cart
    Given I am logged in with username "standard_user" and password "secret_sauce"
    When I add "Sauce Labs Backpack" to the cart
    Then the cart badge should show "1"
    And the cart should contain "Sauce Labs Backpack"

  Scenario: Checkout successfully
    Given I am logged in with username "standard_user" and password "secret_sauce"
    And I have "Sauce Labs Backpack" in the cart
    When I checkout with first name "John", last name "Doe", and postal code "12345"
    Then I should see the order confirmation message "THANK YOU FOR YOUR ORDER"
