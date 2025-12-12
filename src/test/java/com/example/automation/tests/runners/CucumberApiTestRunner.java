package com.example.automation.tests.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/api",
    glue = {"com.example.automation.tests.steps", "com.example.automation.tests.support"},
    plugin = {"pretty"},
    tags = "@api"
)
public class CucumberApiTestRunner { }
