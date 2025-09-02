Feature: User Login and Delete Account

  Background:
    Given I launch the browser
    And I navigate to url "http://automationexercise.com"
    And I verify that home page is visible successfully

  Scenario: Login with valid credentials and delete account
    When I click on "Signup / Login" button
    Then I verify "Login to your account" is visible
    When I enter correct email "dornalanavya123@gmail.com" and password "dosaidli@1516"
    When I click on "login" button
    Then I verify that "Logged in as username" is visible
    When I click on "Delete Account" button
    Then I verify that "ACCOUNT DELETED!" is visible
