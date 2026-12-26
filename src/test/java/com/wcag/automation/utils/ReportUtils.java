package com.wcag.automation.utils;

import java.io.FileWriter;
import java.io.IOException;

public class ReportUtils {
    public static void writeScreenReaderReport(String element, String attribute, String value) {
        try (FileWriter writer = new FileWriter("scan-reports/screen-reader-report.txt", true)) {
            writer.write("Element    : " + element + "\n");
            writer.write("Attribute  : " + attribute + "\n");
            writer.write("Value      : " + (value == null || value.isEmpty() ? "MISSING — VIOLATION" : value) + "\n");
            writer.write("------------------------------------------\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
