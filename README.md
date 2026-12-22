# Selenium Cucumber Test Automation Framework

A BDD UI test automation framework in Java using Selenium WebDriver, Cucumber and TestNG, built with the Page Object Model. It tests the public practice site https://www.saucedemo.com.

## Tech stack
Java 17, Maven, Selenium 4, Cucumber 7, TestNG, GitHub Actions

## Project structure
```
src/test/java/pages     Page objects (BasePage, LoginPage, InventoryPage)
src/test/java/steps     Step definitions
src/test/java/hooks     Browser start/stop and failure screenshots
src/test/java/runners   TestNG + Cucumber runner
src/test/resources/features   Feature files (login, cart)
```

## What is tested
- Login: valid user, wrong password, locked-out user, unknown user
- Cart: add one item, add two items, remove an item

## How to run
Requirements: JDK 17, Maven and Google Chrome or Microsoft Edge.

```
mvn test                    # opens Chrome
mvn test -Dbrowser=edge     # opens Microsoft Edge
mvn test -Dheadless=true    # no browser window
```

The report is created at `target/cucumber-report.html`. Failed scenarios include a screenshot.

## CI
GitHub Actions runs the suite in headless mode on every push.
