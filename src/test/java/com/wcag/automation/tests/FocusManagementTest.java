package com.wcag.automation.tests;

import java.io.FileWriter;
import java.io.IOException;

import org.testng.annotations.Test;

import com.wcag.automation.base.BaseTest;
import com.wcag.automation.pages.FocusManagementPageObjects;

public class FocusManagementTest extends BaseTest {

    private static final String REPORT = "scan-reports/focus-management-report.txt";

    @Test
    public void verifyTabElementFocusedTest() {
        driver.get("https://the-internet.herokuapp.com/login");
        FocusManagementPageObjects focusManagementPageObjects = new FocusManagementPageObjects(driver);
        writeHeader(driver.getCurrentUrl());
        checkFocus("Skip To Content Link", focusManagementPageObjects.verifySkipToContentLinkFocused());
        checkFocus("The Internet", focusManagementPageObjects.verifyTheInternetLinkFocused());
        checkFocus("Username Input", focusManagementPageObjects.verifyUsernameInputFieldFocused());
        checkFocus("Password Input", focusManagementPageObjects.verifyPasswordInputFieldFocused());
        checkFocus("Login Button", focusManagementPageObjects.verifyLoginButtonFocused());
        checkFocus("Elemental Selenium Link", focusManagementPageObjects.verifyElementSeleniumLinkFocused());
        checkFocus("Sauce Labs Link", focusManagementPageObjects.verifySauceLabsLinkFocused());
    }

    private void writeHeader(String url) {
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write("\n=== PAGE: " + url + " ===\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void checkFocus(String elementName, boolean isFocused) {
        String status = isFocused ? "PASS" : "VIOLATION";
        String line = status + " | " + elementName + " | "
                + (isFocused ? "focused correctly" : "focus did not land here");
        System.out.println(line);
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
