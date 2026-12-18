Feature: Register account with Scenario Outline

  Scenario Outline: Register user
    Given I run the "<browser>" browser
    And I open the target web site "file:///C:/Assignment/Register.html"
    When I fill the Birthday box with "01/01/2000"
    And I fill the Firstname box with "Bo"
    And I fill the Lastname box with "<lastName>"
    And I fill the Email Address box with "ChengBarney@gmail.com"
    And I fill the Confirm Email Address box with "ChengBarney@gmail.com"
    And I fill the Password box with "King2026"
    And I fill the Confirm Password box with "<confirmPassword>"
    And the Terms and Conditions is "<checkTerms>"
    And I check the box for Age Confirmation
    And I check the box for Code of Ethics and Conduct
    And I click the "join" button
    Then I should see the message "<message>"

    Examples:
      | lastName | confirmPassword | checkTerms | message                                                                   | browser |
      | Cheng    | King2026        | checked    | THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND                 | Chrome  |
      |          | King2026        | checked    | Last Name is required                                                     | Chrome  |
      | Cheng    | King1998        | checked    | Password did not match                                                    | Chrome  |
      | Cheng    | King2026        | unchecked  | You must confirm that you have read and accepted our Terms and Conditions | Chrome  |
      | Cheng    | King2026        | checked    | THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND                 | Edge    |
      |          | King2026        | checked    | Last Name is required                                                     | Edge    |
      | Cheng    | King1998        | checked    | Password did not match                                                    | Edge    |
      | Cheng    | King2026        | unchecked  | You must confirm that you have read and accepted our Terms and Conditions | Edge    |
      | Cheng    | King2026        | checked    | THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND                 | Firefox |
      |          | King2026        | checked    | Last Name is required                                                     | Firefox |
      | Cheng    | King1998        | checked    | Password did not match                                                    | Firefox |
      | Cheng    | King2026        | unchecked  | You must confirm that you have read and accepted our Terms and Conditions | Firefox |