package com.wcag.automation.tests;

import java.io.FileWriter;
import java.io.IOException;

import org.testng.annotations.Test;

import com.wcag.automation.base.BaseTest;
import com.wcag.automation.pages.KeyboardNavPageObjects;

public class KeyboardNavigationTest extends BaseTest {

    private static final String REPORT = "scan-reports/keyboard-nav-report.txt";
    KeyboardNavPageObjects keyboardNavPageObjects;

    @Test
    public void keyboardNavigationTest() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        keyboardNavPageObjects = new KeyboardNavPageObjects(driver);
        writeHeader(driver.getCurrentUrl());
        // Tab 1 - Skip to content button
        checkNav("Skip to content Link", keyboardNavPageObjects.verifySkipToContentLinkFocused());
        // Tab 2 - The Internet home link
        checkNav("The Internet Link", keyboardNavPageObjects.verifyTheInternetLinkFocused());
        // Tab 3 - Show the fixed page link
        checkNav("Show the fixed page Link", keyboardNavPageObjects.verifyShowTheFixedPageLinkFocused());
        // Tab 4 - Search input
        checkNav("Search Input Field", keyboardNavPageObjects.verifySearchInputFieldFocused());
        // Tab 5 - Size select
        checkNav("Size Select Drop Down", keyboardNavPageObjects.verifySizeSelectDropDownFocused());
        // Tab 6 - Icon button
        checkNav("Icon Button", keyboardNavPageObjects.verifyIconButtonFocused());
        // Tab 7 - Icon link
        checkNav("Icon Home Button", keyboardNavPageObjects.verifyIconHomeLinkFocused());
        // Tab 8 - Div acting as button
        checkNav("A div acting as a button", keyboardNavPageObjects.verifyADivActingAsAButtonButtonFocused());
        // Tab 9 - Elemental Selenium link
        checkNav("Elemental Selenium Link", keyboardNavPageObjects.verifyElementSeleniumLinkFocused());
        // Tab 10 - Sauce Labs link
        checkNav("Sauce Labs Link", keyboardNavPageObjects.verifySauceLabsLinkFocused());
    }

    @Test
    public void keyboardNavigationSkipToContentTest() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        keyboardNavPageObjects = new KeyboardNavPageObjects(driver);
        writeHeader(driver.getCurrentUrl());
        // Tab 1 - Skip to content button
        checkNav("Skip to content Link", keyboardNavPageObjects.verifySkipToContentLinkFocused());
        // Tab 2 - The Internet home link-skipped
        keyboardNavPageObjects.pressEnterOnSkipToContentLink();
        // Tab 3 - Show the fixed page link
        checkNav("Show the fixed page Link", keyboardNavPageObjects.verifyShowTheFixedPageLinkFocused());
        // Tab 4 - Search input
        checkNav("Search Input Field", keyboardNavPageObjects.verifySearchInputFieldFocused());
        // Tab 5 - Size select
        checkNav("Size Select Drop Down", keyboardNavPageObjects.verifySizeSelectDropDownFocused());
        // Tab 6 - Icon button
        checkNav("Icon Button", keyboardNavPageObjects.verifyIconButtonFocused());
        // Tab 7 - Icon link
        checkNav("Icon Home Button", keyboardNavPageObjects.verifyIconHomeLinkFocused());
        // Tab 8 - Div acting as button
        checkNav("A div acting as a button", keyboardNavPageObjects.verifyADivActingAsAButtonButtonFocused());
        // Tab 9 - Elemental Selenium link
        checkNav("Elemental Selenium Link", keyboardNavPageObjects.verifyElementSeleniumLinkFocused());
        // Tab 10 - Sauce Labs link
        checkNav("Sauce Labs Link", keyboardNavPageObjects.verifySauceLabsLinkFocused());
        // Reverse Tab 11 - Sauce Labs link
        // Shift+Tab - back to Elemental Selenium (reverse)
        checkNav("Reverse to Elemental Selenium Link",
                keyboardNavPageObjects.verifyElementSeleniumLinkFocusedReverse());
    }

    private void checkNav(String elementName, boolean isFocused) {
        String status = isFocused ? "PASS" : "VIOLATION";
        String line = status + " | " + elementName + " | " + (isFocused ? "Focused correctly" : "Focused Failed");
        System.out.println(line + "\n");
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeHeader(String url) {
        try (FileWriter writer = new FileWriter(REPORT, true)) {
            writer.write("\n=== PAGE: " + url + " ===\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
