Feature: Gratuity Fund Calculator Automation
  This feature automates MoneyControl Gratuity Fund calculator.

  Scenario: Gratuity Fund Calculator Positive Test
    Given I open the Gratuity Fund calculator page
    When I enter last drawn salary "50000"
    And I enter years of service "5"
    And I click on the submit button
    Then I take a screenshot of the Gratuity Fund result
