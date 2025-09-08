Feature: PF Calculator Automation
  This feature automates MoneyControl PF calculator.

  Scenario: PF Calculator Positive Test
    Given I open the PF calculator page
    When I enter age "40"
    And I enter monthly basic salary "80000"
    And I enter employee contribution "12"
    And I enter employer contribution "12"
    And I enter annual salary increase "10"
    And I enter retirement age "50"
    And I enter current EPF balance "100000"
    And I enter current interest rate "5.1"
    And I click on the calculate button
    Then I take a screenshot of the result

  Scenario: PF Calculator Negative Test
    Given I open the PF calculator page
    When I submit the PF form without values
    Then I take a screenshot of the negative result
