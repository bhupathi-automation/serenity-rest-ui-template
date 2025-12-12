package com.example.automation.tests.steps.ui;

import com.example.automation.ui.pages.LoginPage;
import net.serenitybdd.annotations.Step;

public class LoginSteps {

    LoginPage loginPage;

    @Step("Open login page")
    public void openLoginPage(){ loginPage.open(); }

    @Step("Login as {0}")
    public void loginAs(String username, String password){
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Step("Should see dashboard")
    public void shouldSeeDashboard(){ loginPage.shouldSeeDashboard(); }
}
