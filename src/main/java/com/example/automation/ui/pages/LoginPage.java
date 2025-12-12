package com.example.automation.ui.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;

public class LoginPage extends PageObject {

    @FindBy(id = "username")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login")
    WebElement loginButton;

    public void enterUsername(String u){ username.sendKeys(u); }
    public void enterPassword(String p){ password.sendKeys(p); }
    public void clickLogin(){ loginButton.click(); }

    public void shouldSeeDashboard(){ // stub - in real app, check an element
        // e.g., findBy(".dashboard").shouldBeVisible();
    }
}
