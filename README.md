# Browser Automation Testing Project

A Java, Selenium WebDriver and TestNG practice suite using the public training site **The Internet** (`https://the-internet.herokuapp.com/`). The exercises cover browser navigation, form authentication, checkboxes, XPath/CSS locators, dropdowns, JavaScript alerts, dynamic content, file upload and browser windows.

## Technology
- Java 11+
- Maven
- Selenium WebDriver 4.25
- TestNG 7.10
- WebDriverManager

## Project layout

```text
src/test/java/com/practice/automation/
  core/       BaseTest, driver setup and configuration
  pages/      Page Object classes
  support/    waits, test data and reusable helpers
  day1/ ... day8/  topic-based TestNG exercises
src/test/resources/
  testng.xml, config.properties, test-data/
```

## Run locally
1. Install JDK 11 or newer and Maven.
2. Clone/download this repository.
3. Run `mvn clean test` from the project root.
4. Chrome will be started by Selenium; WebDriverManager helps resolve the matching driver.

The test site is a public demonstration site and can change or be temporarily unavailable. Tests have been prepared against its publicly visible practice pages; they have **not been represented as executed or verified** in this packaged copy. Review selectors and run the suite before relying on results.

## Test areas
- Day 1: title, URL, refresh and browser navigation
- Day 2: valid/invalid form authentication
- Day 3: checkbox interaction and dynamic add/remove controls
- Day 4: XPath and CSS locator practice
- Day 5: native dropdown selection
- Day 6: JavaScript alert, confirm and prompt handling
- Day 7: dynamic loading and hover interactions
- Day 8: file upload and multiple-window handling

## Attribution
This is a learning/practice project assembled by adapting common Selenium training exercises and using the public demo site above. Update this README with your own learning notes and changes, and follow your trainer's rules for attribution and submission.
