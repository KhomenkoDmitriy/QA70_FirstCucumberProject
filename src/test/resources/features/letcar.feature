Feature: LetTheCar

  @addCar
  Scenario: Let the car work
    Given User launches Chrome browser
    When User opens HomePage
    And User clicks on Let car work link
    And User enters valid data for add a car
    Then User verifies is Submitted
    And User quites browser
