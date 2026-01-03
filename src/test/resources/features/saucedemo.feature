Feature: Testing the login and shopping functionality of SauceDemo
  As a user of the SauceDemo online store
  I want to be able to log in, shop, and log out
  So that I can use all the site's features

  Scenario: Successful login with valid credentials
    Given I am on the login page of "https://www.saucedemo.com/"
    When I enter "standard_user" into the username field
    And I enter "secret_sauce" into the password field
    And I click the "Login" button
    Then I should be redirected to the products page
    And I should see the page title "Swag Labs"

  Scenario: Unsuccessful login with an invalid password
    Given I am on the login page of "https://www.saucedemo.com/"
    When I enter "standard_user" into the username field
    And I enter "wrong_password" into the password field
    And I click the "Login" button
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"
    And I should remain on the login page

  Scenario: Successful logout from the profile
    Given I am successfully logged into the system as "standard_user"
    When I click the menu icon in the top left corner
    And I click the "Logout" button from the menu
    Then I should be redirected back to the login page
    And the username and password fields should be empty

  Scenario: Adding a product to the cart
    Given I am successfully logged into the system as "standard_user" and I am on the products page
    When I click the "Add to cart" button for the product "Sauce Labs Backpack"
    Then the shopping cart icon should show that there is "1" item in it