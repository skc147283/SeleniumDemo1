# src/test/resources/features/login_logout.feature
Feature: SauceDemo authentication and shopping

  Scenario: Successful login
    Given user is on login page
    When user logs in with valid credentials
    Then user should be logged in

  Scenario: Login then logout
    Given user is on login page
    When user logs in with valid credentials
    Then user should be logged in
    When user logs out
    Then user should be redirected to login page

  Scenario: Submit shirt order successfully
    Given user is on login page
    When user logs in with valid credentials
    Then user should be logged in
    When user adds a Sauce Labs Bolt T-Shirt to cart
    And user proceeds to checkout
    Then order should be placed successfully

  Scenario: Intentional test failure for Allure report demonstration
    Given user is on login page
    When user logs in with valid credentials
    Then user should be logged in
    And deliberately fail the test to capture failure screenshot
