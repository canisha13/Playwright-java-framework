# Playwright Java Framework

Automation framework built using Playwright, Java and TestNG for the SauceDemo application.

## Features

* Page Object Model (POM)
* TestNG test execution
* Allure Reports
* Extent Reports
* Screenshots on failure
* Video recording on failure
* Trace capture on failure
* Environment configuration (local, QA, staging)
* Parallel test execution
* Positive and negative test scenarios

## Test Coverage

* Login
* Inventory
* Cart
* Logout

## Run Tests

```bash
mvn clean test
```

## Generate Allure Report

```bash
allure serve allure-results
```
