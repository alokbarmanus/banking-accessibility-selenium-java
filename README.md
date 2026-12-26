# Banking Accessibility Selenium Java

Automated accessibility testing framework built with Selenium, axe-core, Java and TestNG.
Scans web pages for WCAG 2.1 AA violations and generates detailed text reports.

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 21 | Programming language |
| Selenium | 4.27.0 | Browser automation |
| axe-core Java | 4.10.1 | WCAG rules engine |
| TestNG | 7.10.2 | Test framework |
| Maven | 3.x | Build tool |

## Project Structure

```
banking-accessibility-selenium-java/
├── scan-reports/                        # Generated accessibility reports
├── src/test/java/com/wcag/automation/
│   ├── base/
│   │   └── BaseTest.java                # ChromeDriver setup and teardown
│   ├── pages/
│   │   ├── FocusManagementPageObjects.java
│   │   ├── FormValidationPageObjects.java
│   │   ├── KeyboardNavPageObjects.java
│   │   └── ScreenReaderPageObjects.java
│   ├── tests/
│   │   ├── AxeScanTest.java             # axe-core full WCAG scan
│   │   ├── ColorContrastTest.java       # Color contrast violations
│   │   ├── FocusManagementTest.java     # Focus order verification
│   │   ├── FormValidationTest.java      # Form label and error accessibility
│   │   ├── KeyboardNavigationTest.java  # Tab order navigation
│   │   └── ScreenReaderTest.java        # ARIA and alt text validation
│   └── utils/
│       ├── AxeUtils.java                # axe-core scan utility
│       └── ReportUtils.java             # Report helper methods
├── .gitignore
├── pom.xml                              # Maven dependencies
├── testng.xml                           # Test suite configuration
└── README.md
```

## How to Run

```bash
mvn test
```

## Reports

Generated automatically in `scan-reports/` after each run:

| File | Description |
|------|-------------|
| axe-violations.txt | Full WCAG axe-core scan results |
| color-contrast-violations.txt | Color contrast violations |
| focus-management-report.txt | Focus order results |
| form-validation-report.txt | Form accessibility results |
| keyboard-nav-report.txt | Keyboard navigation results |
| screen-reader-report.txt | Screen reader attribute results |