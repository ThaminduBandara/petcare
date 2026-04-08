Feature: Add a pet

  Scenario: Successfully add a pet
    Given I have a pet with name "Whiskers"
    When I add the pet
    Then the pet should be saved successfully
