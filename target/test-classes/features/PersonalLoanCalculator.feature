Feature: Personal Loan Calculator Automation
  This feature automates MoneyControl Personal Loan calculator.

  Scenario: Personal Loan Calculator Positive Test
    Given I open the Personal Loan calculator page
    When I enter loan amount "500000"
    And I enter loan interest rate "10"
    And I enter loan tenure "20"
    Then I take a screenshot of the Personal Loan page

  Scenario: Personal Loan Calculator Negative Test
    Given I open the Personal Loan calculator page
    When I enter loan amount "0"
    And I enter loan interest rate "10"
    And I enter loan tenure "20"
    Then I take a screenshot of the Personal Loan negative result
