Feature: OrangeHRM login and logout

  Scenario: Successful login with valid credentials
    Given I am on the OrangeHRM login page
    When I login with username "Admin" and password "admin123"
    Then I should be navigated to the Dashboard page
    And the Dashboard heading should be displayed

  Scenario: Logout from Dashboard
    Given I am logged into OrangeHRM with username "Admin" and password "admin123"
    When I click on the profile dropdown and choose Logout
    Then I should be logged out and navigated back to the login page
    And I close the browser

