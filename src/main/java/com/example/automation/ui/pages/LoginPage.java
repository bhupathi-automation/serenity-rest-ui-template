package com.example.automation.ui.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.assertEquals;

public class LoginPage extends PageObject {

    @FindBy(name = "email")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(xpath = "//*[text()=' Logout']")
    WebElement logoutButton;

    @FindBy(xpath = "//*[text()=' Home']")
    WebElement homeLabel;

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement loginPageLink;

    public void enterUsername(String user){ username.sendKeys(user); }
    public void enterPassword(String pass){ password.sendKeys(pass); }
    public void clickLogin(){ loginButton.click(); }

    public void shouldSeeDashboard(boolean status){ // stub - in real app, check an element
        boolean isVisible = logoutButton.isDisplayed();
        assertEquals(status, isVisible);

    }

    public void clickLoginPageLink() {
        loginPageLink.click();
    }
}
