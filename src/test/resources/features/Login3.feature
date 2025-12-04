Feature: User Login 3

  Scenario: Successful login with valid credentials 3-1
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "problem_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed
    
      Scenario: Successful login with valid credentials 3-2
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "locked_out_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed