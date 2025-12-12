package com.example.automation.tests.support;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Assert;
import io.restassured.response.Response;

public class ExampleApiSteps {

    private Response lastResponse;

    @Given("I GET the health endpoint at {string}")
    public void iGetTheHealthEndpoint(String url) {
        // Use SerenityRest so the request/response are captured in Serenity reports
        lastResponse = SerenityRest.given()
                .when()
                .get(url)
                .then()
                .extract()
                .response();

        // Attach response body and status to Serenity report (SerenityRest already logs it, but this is explicit)
//        SerenityRest.restAssuredThat(r -> r.then().statusCode(lastResponse.getStatusCode()));
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int expectedStatus) {
        Assert.assertEquals(expectedStatus, lastResponse.getStatusCode());
    }
}

