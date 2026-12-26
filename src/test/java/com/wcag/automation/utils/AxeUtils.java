package com.wcag.automation.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;

import com.deque.html.axecore.results.Results;
import com.deque.html.axecore.results.Rule;
import com.deque.html.axecore.selenium.AxeBuilder;

public class AxeUtils {

    public static List<Rule> runAxeScan(WebDriver driver) {
        AxeBuilder axeBuilder = new AxeBuilder();
        Results results = axeBuilder.analyze(driver);
        List<Rule> allViolations = results.getViolations();

        try (FileWriter writer = new FileWriter("scan-reports/axe-violations.txt", true)) {
            writer.write("\n=== PAGE: " + driver.getCurrentUrl() + " ===\n");
            writer.write("Total violations found: " + allViolations.size() + "\n");
            writer.write("==========================================\n");
            if (allViolations.size() > 0) {
                for (Rule violation : allViolations) {
                    System.out.println(
                            violation.getId() + " | " + violation.getImpact() + " | " + violation.getDescription());
                    writer.write("Rule      : " + violation.getId() + "\n");
                    writer.write("Impact    : " + violation.getImpact() + "\n");
                    writer.write("Description: " + violation.getDescription() + "\n");
                    writer.write("------------------------------------------\n");
                }
            } else {
                writer.write("No violations found\n");
                System.out.println("No violation found");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return allViolations;
    }

    public static List<Rule> runColorContrastScan(WebDriver driver) {
        AxeBuilder axeBuilder = new AxeBuilder();
        Results results = axeBuilder.withOnlyRules(List.of("color-contrast")).analyze(driver);
        List<Rule> colorContrastViolations = results.getViolations();
        try (FileWriter writer = new FileWriter("scan-reports/color-contrast-violations.txt", true)) {
            writer.write("\n=== PAGE: " + driver.getCurrentUrl() + " ===\n");
            writer.write("Total violations found: " + colorContrastViolations.size() + "\n");
            writer.write("============================================\n");
            if (colorContrastViolations.size() > 0) {

                for (Rule violation : colorContrastViolations) {
                    System.out.println(
                            violation.getId() + " | " + violation.getImpact() + " | " + violation.getDescription());
                    writer.write("Rule       : " + violation.getId() + "\n");
                    writer.write("Impact     : " + violation.getImpact() + "\n");
                    writer.write("Description: " + violation.getDescription() + "\n");
                    violation.getNodes().forEach(node -> {
                        System.out.println("   Element:   " + node.getHtml());
                        try {
                            writer.write("   Element   " + node.getHtml() + "\n");

                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
                    writer.write("----------------------------------------------------\n");
                }

            } else {
                writer.write("No violation found\n");
                System.out.println("No violation found");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return colorContrastViolations;
    }
}
