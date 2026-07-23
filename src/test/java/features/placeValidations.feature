Feature: Validating Place API

  @AddPlace @Regression
  Scenario Outline: Verify if place is being successfully added using AddPlaceAPI
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When User calls "AddPlaceAPI" with "POST" http request
    Then the API call got Success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created maps to "<name>" using "GetPlaceAPI"

    Examples:
      | name      | language | address |
      | AA Tester | English  | HYD     |
 #     | BB Tester | French   | BLR     |

  @DeletePlace @Regression
  Scenario: Verify if Delete place functionality is working
    Given DeletePlace Payload
    When User calls "DeletePlaceAPI" with "POST" http request
    Then the API call got Success with status code 200
    And "status" in response body is "OK"

