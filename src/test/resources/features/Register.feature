Feature: Register account on required main site

  Background: Happens before each test
    Given I run the Chrome browser
    And I open the target web site "file:///C:/Assignment/Register.html"


  Scenario: Successfully registered user
    When I fill the Birthday box with "01/01/2000"
    And I fill the Firstname box with "Bo"
    And I fill the Lastname box with "Cheng"
    And I fill the Email Address box with "ChengBarney@gmail.com"
    And I fill the Confirm Email Address box with "ChengBarney@gmail.com"
    And I fill the Password box with "King2026"
    And I fill the Confirm Password box with "King2026"
    And I check the box for Terms and Conditions
    And I check the box for Age Confirmation
    And I check the box for Code of Ethics and Conduct
    And I click the "join" button
    Then I should see the message "THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND"

  Scenario: Register without user lastname
    When I fill the Birthday box with "01/01/2000"
    And I fill the Firstname box with "Bo"
    And I fill the Email Address box with "ChengBarney@gmail.com"
    And I fill the Confirm Email Address box with "ChengBarney@gmail.com"
    And I fill the Password box with "King2026"
    And I fill the Confirm Password box with "King2026"
    And I check the box for Terms and Conditions
    And I check the box for Age Confirmation
    And I check the box for Code of Ethics and Conduct
    And I click the "join" button
    Then I should see warning Last Name is required

  Scenario: Registered user with wrong confirm password
    When I fill the Birthday box with "01/01/2000"
    And I fill the Firstname box with "Bo"
    And I fill the Lastname box with "Cheng"
    And I fill the Email Address box with "ChengBarney@gmail.com"
    And I fill the Confirm Email Address box with "ChengBarney@gmail.com"
    And I fill the Password box with "King2026"
    And I fill the Confirm Password box with "King1998"
    And I check the box for Terms and Conditions
    And I check the box for Age Confirmation
    And I check the box for Code of Ethics and Conduct
    And I click the "join" button
    Then I should see warning Password did not match

  Scenario: Registered user unchecked Terms and Conditions
    When I fill the Birthday box with "01/01/2000"
    And I fill the Firstname box with "Bo"
    And I fill the Lastname box with "Cheng"
    And I fill the Email Address box with "ChengBarney@gmail.com"
    And I fill the Confirm Email Address box with "ChengBarney@gmail.com"
    And I fill the Password box with "King2026"
    And I fill the Confirm Password box with "King2026"
    And I check the box for Age Confirmation
    And I check the box for Code of Ethics and Conduct
    And I click the "join" button
    Then I should see warning of Terms and Conditions



