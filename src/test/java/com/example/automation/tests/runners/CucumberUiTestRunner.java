package com.example.automation.tests.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/ui",
        glue = {"com.example.automation.tests.ui"},
        plugin = {"pretty"},
        tags = "@ui"
)
public class CucumberUiTestRunner {
}
