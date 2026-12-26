package com.wcag.automation.tests;

import java.util.List;

import org.testng.annotations.Test;

import com.deque.html.axecore.results.Rule;
import com.wcag.automation.base.BaseTest;
import com.wcag.automation.utils.AxeUtils;

public class AxeScanTest extends BaseTest {

    @Test
    public void axeScanAgainstWcagRules() {
        driver.get("https://the-internet.herokuapp.com/accessibility_issues");
        List<Rule> violations = AxeUtils.runAxeScan(driver);
        System.out.println("Axe-core Scan violations on accessibility_issues page: " + violations.size());
    }

    @Test
    public void axeCoreScanAgainstWcagRulesInResponsivePage() {
        driver.get("https://the-internet.herokuapp.com/responsive");
        List<Rule> violations = AxeUtils.runAxeScan(driver);
        System.out.println("Axe-core Scan violations on responsive page: " + violations.size());
    }
}
