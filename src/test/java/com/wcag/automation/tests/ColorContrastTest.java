package com.wcag.automation.tests;

import java.util.List;

import org.testng.annotations.Test;

import com.deque.html.axecore.results.Rule;
import com.wcag.automation.base.BaseTest;
import com.wcag.automation.utils.AxeUtils;

public class ColorContrastTest extends BaseTest {

    @Test
    public void verifyColorContrastViolationsTest() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        List<Rule> colorContrastViolations = AxeUtils.runColorContrastScan(driver);
        System.out.println("Color contrast violations on accessibility_issues page: " + colorContrastViolations.size());
    }

    @Test
    public void verifyColorContrastViolationInResponsivePageTest() {
        driver.get("https://the-internet.herokuapp.com/responsive");
        List<Rule> violations = AxeUtils.runColorContrastScan(driver);
        System.out.println("Color contrast violations on responsive page: " + violations.size());
    }
}
