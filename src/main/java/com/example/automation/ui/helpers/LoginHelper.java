package com.example.automation.ui.helpers;

import com.example.automation.ui.pages.LoginPage;
import net.serenitybdd.annotations.Step;
import net.thucydides.model.environment.SystemEnvironmentVariables;

public class LoginHelper {
    LoginPage loginPage;

    @Step("Open login page")
    public void openLoginPage() {


        SystemEnvironmentVariables env =
                SystemEnvironmentVariables.createEnvironmentVariables();

        System.out.println("webdriver.driver = " + env.getProperty("webdriver.driver"));
        System.out.println("webdriver.base.url = " + env.getProperty("webdriver.base.url"));

        loginPage.open();
        loginPage.clickLoginPageLink();
        System.out.println("browser opened");
    }

    @Step("Login as {0}")
    public void loginAs(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Step("Should see dashboard")
    public void shouldSeeDashboard() {
        loginPage.shouldSeeDashboard(true);
    }
}
