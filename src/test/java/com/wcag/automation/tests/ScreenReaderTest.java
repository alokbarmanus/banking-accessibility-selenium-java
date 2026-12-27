package com.wcag.automation.tests;

import java.io.FileWriter;
import java.io.IOException;

import org.testng.annotations.Test;

import com.wcag.automation.base.BaseTest;
import com.wcag.automation.pages.ScreenReaderPageObjects;

public class ScreenReaderTest extends BaseTest {

    private static final String REPORT = "scan-reports/screen-reader-report.txt";

    @Test
    public void screenReaderViolationCheckTest() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        ScreenReaderPageObjects p = new ScreenReaderPageObjects(driver);
        writeHeader(driver.getCurrentUrl());
        checkElement("The Internet Link", "text", p.verifyLinkText_TheInternet());
        checkElement("Page Heading h3", "text", p.verifyHeadingText_AccessibilityIssues());
        checkElement("Show Fixed Page Link", "text", p.verifyLinkText_ShowFixedPage());
        checkElement("Profile Image", "alt", p.verifyAlterTextInImage_NoName());
        checkElement("Search Input", "aria-label", p.verifyAriaLabel_InputSearch());
        checkElement("Size Select Dropdown", "aria-label", p.verifyAriaLabel_SizeSelectDropdown());
        checkElement("Icon Button", "aria-label", p.verifyAriaLabel_IconButton());
        checkElement("Icon Link", "aria-label", p.verifyAriaLabel_IconLink());
        checkElement("Div Button", "role", p.verifyRole_DivButton());
        checkElement("Elemental Selenium", "text", p.verifyLinkText_ElementSelenium());
        checkElement("Sauce Labs", "text", p.verifyLinkText_SauceLabs());
    }

    @Test
    public void verifyApplicationLanguage() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        ScreenReaderPageObjects srp = new ScreenReaderPageObjects(driver);
        writeHeader(driver.getCurrentUrl());
        checkElement("Application Language", "tagName", srp.getDomAttributeLanguage());
    }

    private void writeHeader(String url) {
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write("\n=== PAGE: " + url + " ===\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void checkElement(String name, String attribute, String value) {
        boolean isMissing = (value == null || value.isEmpty());
        String status = isMissing ? "VIOLATION" : "PASS";
        String line = status + " | " + name + " | " + attribute + " | " + (isMissing ? "MISSING" : value);
        System.out.println(line);
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
