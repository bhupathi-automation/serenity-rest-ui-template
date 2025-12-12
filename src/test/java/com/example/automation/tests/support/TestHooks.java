package com.example.automation.tests.support;

import com.example.automation.api.helpers.APITestDataManager;
import com.example.automation.api.helpers.ApiHelper;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class TestHooks {
    @Before
    public void beforeScenario(){
        // e.g., clear test-data store, set test context
    }

    @After ("@createUser")
    public void afterScenario(){
        System.out.println("After Scenario - @createUser tag detected, performing cleanup.");
        // cleanup, e.g., delete created users via ApiHelper
        APITestDataManager.cleanup(new ApiHelper());
    }
}
