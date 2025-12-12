package com.example.automation.api.validators;

import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidator {
    public static void validate(Response r, String schemaPath) {
        r.then().assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
    }
}
