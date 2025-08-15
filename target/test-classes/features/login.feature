Feature: Gmail Login

  Scenario: Login with valid credentials
    Given I open the Gmail login page
    When I enter email "your.email@gmail.com" and continue
    And I enter password "yourPassword" and submit
    Then I should see the Gmail inbox