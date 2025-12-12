package com.example.automation.tests.steps.api;

import com.example.automation.api.dto.UserRequest;
import com.example.automation.api.helpers.APITestDataManager;
import com.example.automation.config.ConfigManager;
import com.example.automation.data.factories.UserRequestBuilder;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.Assert.assertEquals;

public class CreateUserApiSteps {

    private final ApiSteps apiSteps = new ApiSteps();

    @Given("a valid user payload")
    public void a_valid_user_payload(){
        UserRequest request = UserRequestBuilder.customUser()
                .withName("Engineer1")
                .withEmail("Engineer1@test.com")
                .withPassword(ConfigManager.get("default.user.password"))
                .build();

        apiSteps.setUserRequest(request);
        System.out.println(request);
    }

    @When("I send a POST request to {string}")
    public void i_send_post_request(String path){
        apiSteps.postTo(path);
    }

    @Then("the response status code should be {int}")
    public void response_status(Integer expected){
        assertEquals(expected.intValue(), apiSteps.getLastResponse().statusCode());
        System.out.println("Response Status Code: " + apiSteps.getLastResponse().statusCode());
    }

    @Then("the response should match the create-user schema")
    public void response_matches_schema(){
        apiSteps.validateSchema("schemas/get-user-response.json");
    }

    @Then("the response should contain the created user with the same name and email")
    public void response_contains_user(){
        apiSteps.assertCreatedUserEqualsRequest();
    }

    @Given("an invalid user payload with missing {string}")
    public void anInvalidUserPayloadWithMissing(String name) {
        UserRequest builder = UserRequestBuilder.customUser()
                .withName(name)
                .withEmail(null)
                .build();
    }

    @And("the response should contain an error message indicating {string} is required")
    public void theResponseShouldContainAnErrorMessageIndicatingIsRequired(String arg0) {

    }

    @Given("a valid user payload with name {string} and email {string}")
    public void aValidUserPayloadWithNameAndEmail(String name, String email) {
        UserRequest request = UserRequestBuilder.customUser()
                .withName(name)
                .withEmail(email)
                .withMobileNumber("9988776655")
                .build();

        apiSteps.setUserRequest(request);
        System.out.println("Created Request parameters are: "+request);

        APITestDataManager.registerUserCredentials(email, request.getPassword());
    }

    @And("the response should match the {string} schema")
    public void theResponseShouldMatchTheSchema(String schemaPath) {
        apiSteps.validateSchema("schemas/" + schemaPath+".json");
    }

    @When("I send a POST request to {string} with form parameters")
    public void iSendAPOSTRequestToWithFormParameters(String path) {
        apiSteps.postToForm(path);
    }

    @Then("verify response body contains message {string}")
    public void verifyResponseBodyContainsMessage(String message) {
        apiSteps.validateResponseMessageContains(message);
    }
}
