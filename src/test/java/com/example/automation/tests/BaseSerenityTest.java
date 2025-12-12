package com.example.automation.tests;

import io.restassured.RestAssured;
import org.junit.Before;

public class BaseSerenityTest {
    protected String baseUrl;

    @Before
    public void init(){
        baseUrl = System.getProperty("api.base.url", "https://api.example.com");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
