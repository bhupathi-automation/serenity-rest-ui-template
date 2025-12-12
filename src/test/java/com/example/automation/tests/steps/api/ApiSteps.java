package com.example.automation.tests.steps.api;

import com.example.automation.api.clients.CommonApiClient;
import com.example.automation.api.dto.UserRequest;
import com.example.automation.api.dto.UserResponse;
import com.example.automation.api.validators.SchemaValidator;
import io.restassured.response.Response;
import lombok.Getter;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

import static org.junit.Assert.assertEquals;

public class ApiSteps {

    private final CommonApiClient client = new CommonApiClient();
    private UserRequest userRequest;
    @Getter
    private Response lastResponse;
    private UserResponse lastUserResponse;

    @Step("Set user request payload")
    public void setUserRequest(UserRequest request){ this.userRequest = request; }

    @Step("POST to {0}")
    public void postTo(String path){
        lastResponse = client.postJson(path, userRequest);
        System.out.println(lastResponse.asString());
        try { lastUserResponse = lastResponse.as(UserResponse.class); } catch(Exception e) { /* ignore */ }
    }

    @Step("POST to form{0}")
    public void postToForm(String path){
        lastResponse = client.postForm(path, userRequest);
        System.out.println(lastResponse.asString());
        try { lastUserResponse = lastResponse.as(UserResponse.class); } catch(Exception e) { /* ignore */ }
    }
    @Step("Validate response with schema {0}")
    public void validateSchema(String schemaPath){
//        lastResponse.then().assertThat().body(io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath));
        if (lastResponse == null) throw new AssertionError("No response to validate");
        SchemaValidator.validate(lastResponse, schemaPath);
    }

    @Step("Assert created user equals request")
    public void assertCreatedUserEqualsRequest(){
        if (lastUserResponse == null) throw new AssertionError("Response not parsed to UserResponse");
        assertEquals(userRequest.getName(), lastUserResponse.getName());
        assertEquals(userRequest.getEmail(), lastUserResponse.getEmail());
    }

    @Step("Validate response message contains {0}")
    public void validateResponseMessageContains(String message) {
        if (lastResponse == null) throw new AssertionError("No response to validate");
        String actualMessage = lastResponse.getBody().jsonPath().get("message");
        Assert.assertEquals("Response message validation", message, actualMessage);
        System.out.println("Actual response message: " + actualMessage);
    }
}
