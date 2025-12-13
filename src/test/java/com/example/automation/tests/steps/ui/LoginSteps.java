package com.example.automation.tests.steps.ui;

import com.example.automation.config.ConfigManager;
import com.example.automation.ui.helpers.LoginHelper;
import com.example.automation.ui.pages.LoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class LoginSteps {
    LoginPage loginPage;

    @Steps
    LoginHelper loginHelper;

    String username = ConfigManager.get("ui.user.email");
    String password = ConfigManager.get("ui.user.password");

    @Given("the login page is open")
    public void theLoginPageIsOpen() {
        loginHelper.openLoginPage();
    }

    @When("user login with valid username and password")
    public void userLoginWithValidUsernameAndPassword() {
        loginHelper.loginAs(username, password);
    }

    @Then("user should see the homepage")
    public void userShouldSeeTheHomepage() {
        loginHelper.shouldSeeDashboard();
    }
}
