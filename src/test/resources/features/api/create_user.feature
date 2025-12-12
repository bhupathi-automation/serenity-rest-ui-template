Feature: Create user via API
  In order to manage users
  As an API consumer
  I want to create users via POST /createAccount

  @createUser @api @smoke
  Scenario: Validate user creation with valid payload
    Given a valid user payload with name "John Doe" and email "John.Doe@test.com"
    When I send a POST request to "/createAccount" with form parameters
    Then the response status code should be 200
    And the response should match the "create-user-response" schema
    And verify response body contains message "User created!"

  @test
  Scenario: Validate user creation with missing required fields
    Given an invalid user payload with missing "name"
    When I send a POST request to "/createAccount" with form parameters
    Then the response status code should be 200
    And verify response body contains message "Bad request, name parameter is missing in POST request."
#    And the response should contain an error message indicating "name" is required
