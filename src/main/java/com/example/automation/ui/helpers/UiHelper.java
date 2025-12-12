package com.example.automation.ui.helpers;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import net.serenitybdd.core.Serenity;

import java.util.function.Supplier;

public class UiHelper {
    private final PageObject page;

    public UiHelper(PageObject page) { this.page = page; }

    @Step("Wait for element to be visible")
    public WebElementFacade waitFor(WebElementFacade element, int seconds) {
        return element.waitUntilVisible().withTimeoutOf(java.time.Duration.ofSeconds(seconds));
    }

    @Step("Safe click on element")
    public void safeClick(WebElementFacade element) {
        try {
            waitFor(element, 10).click();
        } catch (NoSuchElementException ex) {
            // try retry
            page.waitForCondition().until(driver -> element.isPresent());
            element.click();
        }
    }

    @Step("Type into element")
    public void safeType(WebElementFacade element, String text) {
        waitFor(element, 10).clear();
        element.sendKeys(text);
    }

    @Step("Take UI screenshot and attach")
    public void takeScreenshot(String title) {
        try {
            byte[] bytes = ((TakesScreenshot) page.getDriver()).getScreenshotAs(OutputType.BYTES);
//            Serenity.recordReportData().withTitle("Screenshot - " + title).andContentsBytes(bytes);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }

    // helper for retrying a predicate until true
    public void retryUntil(Supplier<Boolean> predicate, int maxAttempts, long delayMs) {
        int i = 0;
        while (i++ < maxAttempts) {
            if (predicate.get()) return;
            try { Thread.sleep(delayMs); } catch (InterruptedException ignored) {}
        }
        throw new AssertionError("Condition not satisfied after retries");
    }
}
