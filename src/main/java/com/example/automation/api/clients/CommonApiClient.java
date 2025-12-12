package com.example.automation.api.clients;

import com.example.automation.config.ConfigManager;
import com.example.automation.utils.FormEncoder;
import com.example.automation.utils.HttpLoggerFilter;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import java.util.Map;

public class CommonApiClient {

    public CommonApiClient(){
        // keep RestAssured baseURI and filters configured so SerenityRest delegates to the same config
        RestAssured.baseURI = ConfigManager.getApiBaseUrl();
        // register logger filter to capture request/response in CI/logs
        RestAssured.filters(new HttpLoggerFilter());
        // (Optional) enable Serenity logging on validation failures
        // SerenityRest.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    public Response get(String path) {
        return SerenityRest.given()
                .when()
                .get(path)
                .andReturn();
    }

    public Response postJson(String path, Object formParams) {
        return SerenityRest.given()
                .contentType("application/json")
                .body(formParams)
                .when()
                .post(path)
                .andReturn();

    }

    public Response postForm(String path, Object dto) {
        Map<String,String> params = FormEncoder.toFormParams(dto);
        return SerenityRest.given()
                .contentType("application/x-www-form-urlencoded")
                .formParams(params)
                .when()
                .post(path)
                .andReturn();
    }

    public Response delete(String path, Object formParams) {
        return SerenityRest.given()
                .body(formParams)
                .when()
                .delete(path)
                .andReturn();
    }

    public Response deleteForm(String path, Object dto) {
        Map<String,String> params = FormEncoder.toFormParams(dto);
        return SerenityRest.given()
                .contentType("application/x-www-form-urlencoded")
                .formParams(params)
                .when()
                .delete(path)
                .andReturn();
    }

    public <T> T postJsonAndAs(String path, Object body, Class<T> clazz) {
        Response r = postJson(path, body);
        return r.as(clazz);
    }
}
