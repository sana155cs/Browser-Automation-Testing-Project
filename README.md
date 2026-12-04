# Browser Automation Testing Project

A consolidated browser automation test suite built with Java, Selenium WebDriver, TestNG and Maven. The project automates key user interactions on the public practice application [The Internet](https://the-internet.herokuapp.com/).

## Technology Stack
- Java 11+
- Maven
- Selenium WebDriver 4.25
- TestNG 7.10
- WebDriverManager

## Project Structure

```text
src/
└── test/
    ├── java/com/practice/automation/
    │   ├── core/       WebDriver setup, base test and site configuration
    │   ├── pages/      Page Object Model classes
    │   ├── support/    Wait utilities, browser actions and test data
    │   └── tests/      Consolidated TestNG test classes
    └── resources/
        ├── config.properties
        ├── testng.xml
        └── test-data/
            └── sample-upload.txt
docs/
  test-plan.md
  learning-log.md
```

## Automated Test Coverage
- Browser navigation, page title, refresh and browser history
- Login form validation and logout
- Checkbox state and dynamic add/remove controls
- CSS and XPath locator strategies
- Dropdown selection
- JavaScript alerts, confirmations and prompts
- Dynamic loading and context-menu interactions
- File upload and multiple browser windows

The test classes share one Maven project, one TestNG suite and common browser setup. Reusable page objects and support utilities keep the test code organized.

## Run Locally
1. Install JDK 11 or newer and Maven.
2. Clone this repository.
3. Run `mvn clean test` from the project root.
4. Chrome is launched by Selenium; WebDriverManager resolves the browser driver.

The tests target a public demonstration site that may change or be temporarily unavailable. Review the selectors and run the suite in your environment before relying on test results. This repository does not claim that tests have passed unless they have been run and verified.

## Attribution
This is a learning project based on common Selenium practice scenarios and the public demo site above. Review and understand the tests, add your own learning notes, and follow your trainer's requirements for attribution and submission.
