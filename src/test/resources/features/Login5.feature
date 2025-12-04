Feature: User Login 5

  Scenario: Successful login with valid credentials 5-1
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "visual_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed
    
      Scenario: Successful login with valid credentials 5-2
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "locked_out_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed
    
      Scenario: Successful login with valid credentials 5-3
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "locked_out_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed
    
      Scenario: Successful login with valid credentials 5-4
    Given I navigate to "https://www.saucedemo.com/"
    When I enter "locked_out_user" into the field "UserNameField"
    And I enter "secret_sauce" into the field "PasswordField"
    And I click on the element "LoginButton"
    Then I expect that element "Product" is displayed