package com.example.automation.ui.helpers;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.Cookie;

public class BrowserCookieHelper {
    private final PageObject page;

    public BrowserCookieHelper(PageObject page) {
        this.page = page;
    }

    public void setCookie(String name, String value, String domain) {
        Cookie cookie = new Cookie.Builder(name, value).domain(domain).build();
        page.getDriver().manage().addCookie(cookie);
    }

    public void clearAll() {
        page.getDriver().manage().deleteAllCookies();
    }
}
