#Feature: Register User Account
#
#  Background:
#    Given I launch the browser
#    And I navigate to url "http://automationexercise.com"
#    And I verify that home page is visible successfully
#
#  @smoketest
#  Scenario: Creating User Account
#    When click on 'Signup / Login' button
#    Then Verify 'New User Signup!' is visible
#    When Enter name "Navya" and email address "dornalanavya123@gmail.com"
#    When Click 'Signup' button
#    Then Verify that 'ENTER ACCOUNT INFORMATION' is visible
#    When Fill details: Title, Name, Email, Password, Date of birth
#    When Select checkbox 'Sign up for our newsletter!'
#    When Select checkbox 'Receive special offers from our partners!'
#    When Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
#    When Click 'Create Account button'
#    Then Verify that 'ACCOUNT CREATED!' is visible
#    When Click 'Continue' button
#    Then Verify that 'Logged in as username' is visible
#    When Click 'Delete Account' button
#    Then Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
#
