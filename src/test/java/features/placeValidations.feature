Feature: Validating Add Place API with multiple test data
@AddPlace
Scenario Outline: Verify Add Place API with different payload values
    Given Add Place Payload with <lat>, <lng>, <accuracy>, "<name>", "<phone>", "<address>", "<website>", "<language>"
    When user calls "ADD_PLACE" with "POST" http request
    Then the API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And Verify place_Id created maps to "<name>" using "GET_PLACE"

    Examples:
      | lat      | lng       | accuracy | name                        | phone                 | address                                  | website                     | language    |
      | 19.07609 | 72.877426 | 65       | Sunrise Heights Apartments | (+91) 912 345 6789     | 12, Linking Road, Bandra West, Mumbai    | https://sunriseheights.in   | English-IN |


@DeletePlace
Scenario: Verify Delete Place API
	Given Delete Place Payload
	When user calls "DELETE_PLACE" with "POST" http request
    Then the API call got success with status code 200
    And "status" in response body is "OK"
