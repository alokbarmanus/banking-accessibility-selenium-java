package com.wcag.automation.tests;

import java.io.FileWriter;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.wcag.automation.base.BaseTest;
import com.wcag.automation.pages.FormValidationPageObjects;

public class FormValidationTest extends BaseTest {

    @Test
    public void formViolationValidationTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/login");
        FormValidationPageObjects formValidationPageObjects = new FormValidationPageObjects(driver);
        // Verify label is associated to input
        String labelFor_username = formValidationPageObjects.getUsernameForAttribute();
        String inputId_username = formValidationPageObjects.getUsernameInputId();
        Assert.assertEquals(labelFor_username, inputId_username,
                "Username label 'for' does not match input 'id' — screen reader cannot announce field");
        String labelFor_password = formValidationPageObjects.getPasswordForAttribute();
        String inputId_password = formValidationPageObjects.getPasswordInputId();
        Assert.assertEquals(labelFor_password, inputId_password,
                "Password label 'for' does not match input 'id' — screen reader cannot announce field");
        // Submit form with wrong credentials
        formValidationPageObjects.clickOnLoginButton();
        Thread.sleep(5000);
        // Verify error message text is not empty
        String text_errorMessage = formValidationPageObjects.getErrorMessageText();
        Assert.assertFalse(text_errorMessage.isEmpty(), "Error message not shown after failed login");
        // Verify error message is accessible to screen reader
        String role_errorMessage = formValidationPageObjects.getErrorMessageRoleAttribute();
        String aria_live_errorMessage = formValidationPageObjects.getErrorMessageAriaLiveAttribute();
        Assert.assertTrue(text_errorMessage.contains("Your username is invalid!"));
        boolean check1 = "alert".equals(role_errorMessage);
        boolean check2 = aria_live_errorMessage != null && !aria_live_errorMessage.isBlank();
        String status = (check1 || check2) ? "PASS" : "VIOLATION";
        System.out
                .println(status + " | Error Message | role/aria-live | " + (check1 || check2 ? "Present" : "MISSING"));
        try (FileWriter writer = new FileWriter("scan-reports/form-validation-report.txt", true)) {
            writer.write(status + " | Error Message | role/aria-live | " + (check1 || check2 ? "Present" : "MISSING")
                    + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
